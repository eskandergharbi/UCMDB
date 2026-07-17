INSERT INTO functionalrole (
    functionalroleid,
    name,
    changedate,
    external_code,
    catalogid,
    changedby,
    insertdate,
    insertedby,
    net_status
)
    SELECT
        upper(replace(sys_guid(),
                      '-',
                      '')),
        'AMF',
        NULL,
        NULL,
        '1',
        'superUser',
        NULL,
        NULL,
        'Planned'
    FROM
        dual a
    WHERE
        NOT EXISTS (
            SELECT
                name
            FROM
                functionalrole
            WHERE
                name = 'AMF'
        );

INSERT INTO functionalrole (
    functionalroleid,
    name,
    changedate,
    external_code,
    catalogid,
    changedby,
    insertdate,
    insertedby,
    net_status
)
    SELECT
        upper(replace(sys_guid(),
                      '-',
                      '')),
        'UPF',
        NULL,
        NULL,
        '1',
        'superUser',
        NULL,
        NULL,
        'Planned'
    FROM
        dual a
    WHERE
        NOT EXISTS (
            SELECT
                name
            FROM
                functionalrole
            WHERE
                name = 'UPF'
        );

INSERT INTO functionalrole (
    functionalroleid,
    name,
    changedate,
    external_code,
    catalogid,
    changedby,
    insertdate,
    insertedby,
    net_status
)
    SELECT
        upper(replace(sys_guid(),
                      '-',
                      '')),
        'SMF',
        NULL,
        NULL,
        '1',
        'superUser',
        NULL,
        NULL,
        'Planned'
    FROM
        dual a
    WHERE
        NOT EXISTS (
            SELECT
                name
            FROM
                functionalrole
            WHERE
                name = 'SMF'
        );

COMMIT;