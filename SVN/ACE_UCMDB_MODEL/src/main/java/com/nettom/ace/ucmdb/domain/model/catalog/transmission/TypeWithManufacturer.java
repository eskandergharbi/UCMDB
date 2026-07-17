package com.nettom.ace.ucmdb.domain.model.catalog.transmission;

import com.nettom.ace.ucmdb.domain.model.catalog.Manufacturer;

/**
 * @author majouz
 *
 */
public interface TypeWithManufacturer {
	
	Manufacturer getManufacturer();
	void setManufacturer(Manufacturer manufacturer);

}
