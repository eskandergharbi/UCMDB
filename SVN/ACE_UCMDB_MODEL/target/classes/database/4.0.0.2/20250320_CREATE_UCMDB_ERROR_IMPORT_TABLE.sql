CREATE TABLE ucmdb_error_import (
    import_id VARCHAR(255) PRIMARY KEY,
    insetBy VARCHAR(100),
    start_date TIMESTAMP,
    parent_process VARCHAR(255),
    file_name VARCHAR(255)  NULL
);