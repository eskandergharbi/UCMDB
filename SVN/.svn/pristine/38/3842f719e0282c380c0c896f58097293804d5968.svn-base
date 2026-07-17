package com.nettom.ace.ucmdb.ui.common.dm.service;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.nettom.ace.ucmdb.ui.common.dm.dto.FileInformation;
import com.nettom.ace.ucmdb.ui.common.dm.dto.NodeDetails;
import com.nettom.ace.ucmdb.ui.common.dm.dto.PageDetails;
import com.nettom.ace.ucmdb.ui.common.dm.ui.DMConstants;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ErrorDialog;
import com.vaadin.flow.component.html.Span;

public class DocumentManagementRestApi {
	private String basicUrl;
	private ErrorDialog dmDialog;
	public DocumentManagementRestApi(String basicUrl) {
		super();
		this.basicUrl = basicUrl;

	}

	public PageDetails getFilesInformationforNode(String nodeType, String nodeId, String nodeName,String category,String name,int pageNum,int pageSize) {

		try {
			RestTemplate restTemplate = new RestTemplate();
			String apiUrl = basicUrl + DMConstants.GET_FILES_INFO_NODE +
					"?pageNum=" + pageNum +
					"&pageSize=" + pageSize +
					"&nodeType=" + nodeType +
					"&nodeId=" + nodeId +
					"&nodeName=" + nodeName +
					"&category=" + (category != null ? category : "") +
					"&fileName=" + (name != null ? name : "");
			ResponseEntity<PageDetails> response = restTemplate.exchange(apiUrl,
					org.springframework.http.HttpMethod.GET, null,
					new ParameterizedTypeReference<PageDetails>() {
			});

			return response.getBody();
		} catch (Exception e) {
			if(dmDialog==null || !dmDialog.isOpened()) {
				dmDialog = new ErrorDialog(DMConstants.ERROR_SERVER,new Span(DMConstants.SERVER),DMConstants.OK);
				dmDialog.open();
			}
			return null;
		}
	}
	public void applyChanges(NodeDetails nodeDetails) {
		try {

			RestTemplate restTemplate = new RestTemplate();
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.registerModule(new JavaTimeModule());
			objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

			MappingJackson2HttpMessageConverter messageConverter = new MappingJackson2HttpMessageConverter(objectMapper);
			restTemplate.setMessageConverters(Collections.singletonList(messageConverter));

			String apiUrl = basicUrl + DMConstants.APPLY_CHANGES;
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<NodeDetails> requestEntity = new HttpEntity<>(nodeDetails, headers);
			restTemplate.postForEntity(apiUrl, requestEntity, void.class);
		} catch (Exception e) {
			if(dmDialog==null || !dmDialog.isOpened()) {
				dmDialog = new ErrorDialog(DMConstants.ERROR_SERVER,new Span(DMConstants.SERVER),DMConstants.OK);

				dmDialog.open();
			}
			e.printStackTrace();

		}
	}


	public void deleteNodeDocuments(String nodeType, String nodeId) {

		try {
			RestTemplate restTemplate = new RestTemplate();
			String apiUrl = basicUrl + DMConstants.DELETE_NODE + nodeType + "/" + nodeId;

			restTemplate.delete(apiUrl);

		} catch (Exception e) {
			if(dmDialog==null || !dmDialog.isOpened()) {
				dmDialog = new ErrorDialog(DMConstants.ERROR_SERVER,new Span(DMConstants.SERVER),DMConstants.OK);
				dmDialog.open();
			}

		}
	}

	public byte[] downLoadFileBytes(FileInformation info) {
		try {
			RestTemplate restTemplate = new RestTemplate();
			String apiUrl = basicUrl + DMConstants.DOWNLOAD_FILE_BYTES;
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(Collections.singletonList(MediaType.APPLICATION_OCTET_STREAM));
			HttpEntity<FileInformation> requestEntity =
			        new HttpEntity<>(info, headers);

			ResponseEntity<byte[]> response = restTemplate.exchange(apiUrl, HttpMethod.POST, requestEntity,
					byte[].class);
			if (response.getStatusCode().is2xxSuccessful()) {
				return response.getBody();
			} else {
				return null;
			}
		} catch (Exception e) {
			if(dmDialog==null || !dmDialog.isOpened()) {
				dmDialog = new ErrorDialog(DMConstants.ERROR_SERVER,new Span(DMConstants.SERVER),DMConstants.OK);

				dmDialog.open();
			}
			return null;
		}
	}

	public Set<String> getCategories(String nodeType, String nodeId, String nodeName) {
		try {
			RestTemplate restTemplate = new RestTemplate();
			String apiUrl = basicUrl + DMConstants.GET_CATEGORIES +
					"?nodeType=" + nodeType +
					"&nodeId=" + nodeId +
					"&nodeName=" + nodeName;
			ResponseEntity<Set<String>> response = restTemplate.exchange(apiUrl,
					org.springframework.http.HttpMethod.GET, null,
					new ParameterizedTypeReference<Set<String>>() {
			});

			return response.getBody();
		} catch (Exception e) {
			if(dmDialog==null || !dmDialog.isOpened()) {

				dmDialog = new ErrorDialog(DMConstants.ERROR_SERVER,new Span(DMConstants.SERVER),DMConstants.OK);
				dmDialog.open();
			}
			return new HashSet<String>();
		}
	}

}
