DROP TABLE IF EXISTS application_documents;
DROP TABLE IF EXISTS job_application_notes;
DROP TABLE IF EXISTS job_applications;
DROP TABLE IF EXISTS job_offers;
DROP TABLE IF EXISTS documents;
DROP TABLE IF EXISTS companies;

CREATE TABLE companies (
	id BIGSERIAL PRIMARY KEY,
	name VARCHAR(255) NOT NULL,
	website_url VARCHAR(500),
	street VARCHAR(255),
	postcode VARCHAR(20),
	city VARCHAR(120),
	industry VARCHAR(120),
	summary TEXT,
	extra_json JSONB,
	created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE job_offers (
	id BIGSERIAL PRIMARY KEY,
	company_id BIGINT NOT NULL REFERENCES companies (id) ON DELETE RESTRICT,
	job_title VARCHAR(500) NOT NULL,
	job_url VARCHAR(500),
	found_at VARCHAR(255),
	work_mode VARCHAR(50),
	city VARCHAR(120),
	tasks TEXT,
	requirements TEXT,
	raw_job_text TEXT,
	created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE job_applications (
	id BIGSERIAL PRIMARY KEY,
	job_offer_id BIGINT NOT NULL REFERENCES job_offers (id) ON DELETE RESTRICT,
	status VARCHAR(50) NOT NULL DEFAULT 'DRAFT',
	applied_at DATE,
	next_action_date DATE,
	created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE job_application_notes (
	id BIGSERIAL PRIMARY KEY,
	job_application_id BIGINT NOT NULL REFERENCES job_applications(id) ON DELETE CASCADE,
	content TEXT NOT NULL,
	created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE documents (
	id BIGSERIAL PRIMARY KEY,
	doc_type VARCHAR(50) NOT NULL,
	filename VARCHAR(255) NOT NULL,
	stored_path VARCHAR(500) NOT NULL,
	created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
	CONSTRAINT uq_document_id_type UNIQUE (id, doc_type)	
);

CREATE TABLE application_documents (
	job_application_id BIGINT NOT NULL REFERENCES job_applications(id) ON DELETE CASCADE,
	document_id BIGINT NOT NULL,
	doc_type VARCHAR(50) NOT NULL,
	sent_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
	PRIMARY KEY (job_application_id, document_id),
	CONSTRAINT fk_app_docs_document
			FOREIGN KEY (document_id, doc_type)
			REFERENCES documents (id, doc_type)
			ON DELETE RESTRICT	
);

CREATE UNIQUE INDEX uq_single_use_cover_letter
ON application_documents (document_id)
WHERE doc_type = 'COVER_LETTER';