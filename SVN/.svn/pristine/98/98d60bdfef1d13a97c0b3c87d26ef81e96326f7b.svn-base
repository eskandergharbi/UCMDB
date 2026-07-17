create or replace view ucmdb_service_account_vw as 
select 
 sa.*,
 customer.customer_id as customerid,
 customer.customer_name,
 customer.customer_category,
 stc.sla_configuration_ids as service_type_slaids,
 stc.service_type,
 sla.category as sla_category
 from service_account sa
 left join customer        customer on sa.customer_id = customer.id 
 left join service_type_configuration stc on sa.service_type_configuration_id = stc.id
 left join sla_configuration sla on sa.sla_configuration_id = sla.id;