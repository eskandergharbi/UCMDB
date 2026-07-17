package com.nettom.ace.ucmdb.domain.repository.view;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

public interface InvRouterRepository extends NetworkElementRepository<InvRouter, String> {

	@Query("select r.manufacturer from InvRouter r where r.id=:routerId")
	String findManufacturerNameByRouterId(@Param("routerId")String routerId);

}
