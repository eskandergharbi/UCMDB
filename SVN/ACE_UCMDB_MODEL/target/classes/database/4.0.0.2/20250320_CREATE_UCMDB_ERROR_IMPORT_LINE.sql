CREATE TABLE ucmdb_error_import_line (
    line_id VARCHAR(255) PRIMARY KEY,
    ucmdb_error_import_id VARCHAR(255) NOT NULL,
    row_number INT,
    message VARCHAR(255),
    category VARCHAR(255),
    node_type VARCHAR(255),
       
    CONSTRAINT fk_import FOREIGN KEY (ucmdb_error_import_id) 
    REFERENCES ucmdb_error_import(import_id) ON DELETE CASCADE
);