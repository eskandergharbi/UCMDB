package com.nettom.ace.ucmdb.ui.common.dm.ui;

import java.awt.Desktop;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;

import com.mobinets.nep.vaadin.custom.ui.filters.input.FilterInput;
import com.mobinets.nep.vaadin.custom.ui.filters.operation.predicate.BooleanFilters;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.common.dm.dto.FileInformation;
import com.nettom.ace.ucmdb.ui.common.dm.dto.NodeDetails;
import com.nettom.ace.ucmdb.ui.common.dm.dto.PageDetails;
import com.nettom.ace.ucmdb.ui.common.dm.dto.UploadAttachmentUtils;
import com.nettom.ace.ucmdb.ui.common.dm.service.DocumentManagementRestApi;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.Grid.SelectionMode;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MultiFileMemoryBuffer;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.hierarchy.HierarchicalQuery;
import com.vaadin.flow.data.provider.hierarchy.TreeData;
import com.vaadin.flow.data.provider.hierarchy.TreeDataProvider;
import com.vaadin.flow.data.renderer.LocalDateTimeRenderer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.server.StreamResource;
/**
 *
 * @author Manita
 *
 */
public class ManageDocumentComponent extends VerticalLayout implements BeforeEnterObserver{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private static final String fileSeperator = File.separator;
	private static final String[] illegalCharacters = { "~", "!", "@", "#", "$", "%", "^", "&", "*", "(", ")", "`", ";", "<", ">", "?", ",", "[", "]", "{", "}", "‘", "”", "|", "/", ":", File.separator};

	private String nodeType = null;
	private String elementObjectId;
	private String nodeName;
	private DocumentManagementRestApi documentManagementService;
	private List<FileInformation> fileInformations = new ArrayList<>();
	private TreeData<FileInformation> treeData = new TreeData<>();
	private List<FileInformation> filesAddedByUser = new LinkedList<FileInformation>();
	private List<FileInformation> filesDeletedByUser = new LinkedList<FileInformation>();
	private Map<FileInformation, List<FileInformation>> map;
	private FileInformation selectedFolder=null;
	private FileInformation containerInfo=null;
	private String userID=null;
	private FileInformation parent=null;
	private FileInformation selected=null;
	private FileInformation info = null;
	private FileInformation toDownload=null;
	private String selectedCategory=null;
	private String filterName=null;
	private ManageDocumentPage manageDocumentPage;
	private int pageNum;
	private  int pageSize;
	private ComboBox<Integer> rowsPerPage;
	private long totalElements;
	public PageDetails pageDetails;
	private TreeGrid<FileInformation> grid;
	private Span paginationInfo ;
	private Button decrementButton;
	private Button incrementButton;
	public static class Form {
		private String valueCategory;
		public String getValue() {
			return valueCategory;
		}

		public void setValue(String value) {
			this.valueCategory = value;
		}
	}
	public ManageDocumentComponent(String elementObjectId, String nodeType,String nodeName,DocumentManagementRestApi service,ManageDocumentPage manageDocumentPage,int pageNum,int pageSize,String category) {
		this.nodeType=nodeType;
		this.elementObjectId=elementObjectId;
		this.nodeName=nodeName;
		
		this.documentManagementService=service;
		this.manageDocumentPage=manageDocumentPage;
		this.selectedCategory=category;
		this.filterName=null;
		this.pageNum=pageNum;
		this.pageSize=pageSize;
		this.paginationInfo = new Span();
		setSizeFull();
		buildUi();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
	}

	private void initData()  {

		pageDetails = documentManagementService.getFilesInformationforNode(nodeType, elementObjectId,nodeName,selectedCategory,filterName,pageNum,pageSize);
		if(pageDetails!=null) {
			fileInformations=pageDetails.getFileInformations();
			totalElements=pageDetails.getTotalElements();
		}
		if(fileInformations==null)
			fileInformations=new ArrayList<FileInformation>();
		map=buildLinkedMapFileInformations(fileInformations);
		userID=AuthenticationUtils.getUserName();
	}


	private void buildUi() {

		grid = new TreeGrid<FileInformation>();
		grid.setSelectionMode(SelectionMode.SINGLE);
		grid.addHierarchyColumn(FileInformation::getFileName).setHeader(DMConstants.NAME).setKey(DMConstants.NAME);
		grid.addColumn(FileInformation::getUserId).setHeader(DMConstants.AUTHOR);
		grid.addColumn(new LocalDateTimeRenderer<FileInformation>(FileInformation::getFileDate, DateTimeFormatter.ofPattern(DMConstants.DATE_PATTERN))).setHeader(DMConstants.DATE);
		grid.addColumn(FileInformation::getFileSize).setHeader(DMConstants.SIZE);
		grid.addColumn(FileInformation::getCategory).setHeader(DMConstants.CATEGORY);
		HeaderRow headerRow = grid.getHeaderRows().size() > 1 ? grid.getHeaderRows().get(1) : null;
		if (headerRow == null)
			headerRow = grid.appendHeaderRow();
		BooleanFilters<String> boardGridFilters = new BooleanFilters<>();
		FilterInput<?> mainContactFilter = boardGridFilters.newPropFilter(String.class, fileInformation -> fileInformation,
				filter ->{ this.filterName=filter.toString();
				updateTreeGrid(selectedCategory, filterName);
				});

		headerRow.getCell(grid.getColumnByKey(DMConstants.NAME)).setComponent(mainContactFilter);

		updateTreeGrid(selectedCategory, filterName);

		rowsPerPage = new ComboBox<>();
		rowsPerPage.setItems(5,10, 20, 50, 100);
		rowsPerPage.setValue(pageSize);
		updatePaginationInfo();

		incrementButton = new Button("", VaadinIcon.ANGLE_RIGHT.create());
		incrementButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		decrementButton = new Button("", VaadinIcon.ANGLE_LEFT.create());
		decrementButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		rowsPerPage.addValueChangeListener(event -> {
			
			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(
			        UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)
			));

			parameters.put("page_num", Arrays.asList("0"));
			parameters.put("page_size",Arrays.asList(event.getValue()+""));
			parameters.put("category", Arrays.asList("ALL"));

			QueryParameters params = new QueryParameters(parameters);

			String route = DmUtils.getUrlByPossibleNodeType(PossibleNodeType.valueOf(nodeType)) + AppRouteConstant.DOCUMENTS;

			
			UcmdbUIUtils.navigate(route, params);
		});
		incrementButton.addClickListener(event -> {
			if ((pageNum + pageSize) < totalElements) {
				pageNum ++;
				navigateToNextPage();
			}
			enableBtns();
		});
		decrementButton.addClickListener(event -> {
			if (pageNum > 0) {
				pageNum --;
				navigateToNextPage();
			}
			enableBtns();
		});
		enableBtns();
		HorizontalLayout paginationBar = new HorizontalLayout();
		paginationBar.setWidthFull();
		paginationBar.setAlignItems(FlexComponent.Alignment.CENTER);
		paginationBar.setJustifyContentMode(JustifyContentMode.BETWEEN);

		HorizontalLayout rowsPerPageLayout = new HorizontalLayout();
		rowsPerPageLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		rowsPerPageLayout.add(new Span(DMConstants.ROWS_PER_PAGE), rowsPerPage);

		HorizontalLayout paginationControls = new HorizontalLayout();
		paginationControls.setAlignItems(FlexComponent.Alignment.CENTER);
		paginationControls.add(decrementButton, incrementButton);

		paginationBar.add(
				rowsPerPageLayout,
				paginationInfo,
				paginationControls
				);

		add(grid, paginationBar);


	}

	private void navigateToNextPage() {
	 
		Map<String, List<String>> parameters = new HashMap<>();
		parameters.put(AppConst.ELEMENT_ID, Arrays.asList(
		        UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)
		));

		parameters.put("page_num", Arrays.asList(pageNum+""));
		parameters.put("page_size",Arrays.asList(pageSize+""));
		parameters.put("category", Arrays.asList("ALL"));

		QueryParameters params = new QueryParameters(parameters);

		String route = DmUtils.getUrlByPossibleNodeType(PossibleNodeType.valueOf(nodeType)) + AppRouteConstant.DOCUMENTS;

		
		UcmdbUIUtils.navigate(route, params);

	}

	private void enableBtns() {
		decrementButton.setEnabled(pageNum > 0);
		incrementButton.setEnabled((pageNum + 1) * pageSize < totalElements);
	}
	public void updatePaginationInfo() {
		if((totalElements<pageNum * pageSize+1) && pageNum>0) {
			pageNum--;
			navigateToNextPage();
		}
		int start =(int)Math.min( (pageNum * pageSize) + 1, totalElements);
		int end = (int) Math.min((pageNum + 1) * pageSize, totalElements);
		paginationInfo.setText(start + "–" + end + " of " + totalElements);
	}
	public TreeGrid<FileInformation> getTreeGrid() {
		return grid;
	}
	public void updateTreeGrid(String category,String name) {
		this.selectedCategory=category;
		this.filterName=name;
		initData();
		treeData.clear();
		for (FileInformation file : fileInformations) {
			if (file.getParentFolder() == null) {
				treeData.addItem(null, file);
			}
		}


		for (FileInformation file : fileInformations) {
			if (file.getParentFolder() != null && fileInformations.contains(file.getParentFolder())) {
				treeData.addItem(file.getParentFolder(), file);
			}
		}

		TreeDataProvider<FileInformation> dataProvider = new TreeDataProvider<>(treeData);
		grid.setDataProvider(dataProvider);


	}

	public boolean saveChangements() {


		AtomicReference<String> errorMessage = new AtomicReference<>("");
		try {
			NodeDetails nodeDetails = new NodeDetails(nodeType,elementObjectId,nodeName,filesAddedByUser,new ArrayList<>(), filesDeletedByUser);
			documentManagementService.applyChanges(nodeDetails);
			filesAddedByUser = new LinkedList<>();
			filesDeletedByUser = new LinkedList<>();
			map = null;
			updateTreeGrid(selectedCategory, filterName);
		} catch (Exception e) {
			errorMessage.set(e.getMessage());


			NotificationManager.autoCloseableErrorNotification(
					errorMessage.get().isEmpty() ?  DMConstants.ERROR_WHILE_SAVE :e.getMessage() , 3000);


		}

		return true;
	}



	public void addNewFolder() {
		selectedFolder=null;
		if(!grid.getSelectedItems().isEmpty()) {

			Iterator<FileInformation> iterator = grid.getSelectedItems().iterator();
			if (iterator.hasNext()) {
				selectedFolder = iterator.next();

			}
		}
		if(selectedFolder == null)
			selectedFolder = getRoot();
		if(selectedFolder == null)
			return;
		if(selectedFolder != null && selectedFolder.isDirectory())
		{

			TextField folderNameField = new TextField(DMConstants.FOLDER_NAME);
			folderNameField.setWidthFull();
			DmDialog dialog = new DmDialog(DMConstants.ENTER_FOLDER_NAME,folderNameField,DMConstants.CREATE,()-> {
				String name = folderNameField.getValue();
				if (name != null && !name.isEmpty()) {

					name = name.trim();
					if (isContainIllegalCharacters(name)) {

						NotificationManager.autoCloseableErrorNotification(
								DMConstants.FOLDER_NAME_VALIDATION, 3000);
					} else {
						String path = selectedFolder.getFullPath() + fileSeperator + name;
						FileInformation newFolder = new FileInformation(name, path, true);
						newFolder.setParentFolder(selectedFolder);

						if (!fileWithSameNameAlreadyExists(newFolder)) {
							newFolder.setUserId(userID);
							newFolder.setNodeName(nodeName);
							newFolder.setPossibleNodeType(nodeType);
							newFolder.setFileDate(LocalDateTime.now());
							filesAddedByUser.add(newFolder);
							fileInformations.add(newFolder);
							saveChangements();
							grid.getDataProvider().refreshItem(selectedFolder);
							grid.expand(selectedFolder);

						} else {

							NotificationManager.autoCloseableErrorNotification(
									DMConstants.FOLDER_EXIST, 3000);
						}
					}
				}
			},null);

			dialog.open();

		}
	}

	private FileInformation getRoot() {
		DataProvider<FileInformation, ?> genericProvider = grid.getDataProvider();

		if (!(genericProvider instanceof TreeDataProvider)) {
			throw new IllegalStateException(DMConstants.INCORRECT_DATA);
		}

		TreeDataProvider<FileInformation> dataProvider = (TreeDataProvider<FileInformation>) genericProvider;

		Stream<FileInformation> rootItems;
		try {
			rootItems = dataProvider.fetchChildren(new HierarchicalQuery<>(null, null));
		} catch (NullPointerException e) {
			throw new IllegalStateException(DMConstants.FAILED_FETCH_ROOT, e);
		}
		if (rootItems != null) {
			Optional<FileInformation> rootItem = rootItems.findFirst();

			if (rootItem.isPresent()) {
				return rootItem.get();
			} else {
				throw new IllegalStateException(DMConstants.NO_ROOT);
			}
		} else {
			throw new IllegalStateException(DMConstants.NO_CHILDREN);
		}
	}



	private boolean isContainIllegalCharacters(String fileName) {
		for (String ch : illegalCharacters)
		{
			if(fileName.contains(ch))
				return true;
		}
		return false;
	}
	public  LinkedHashMap<FileInformation, List<FileInformation>> buildLinkedMapFileInformations(Collection<FileInformation> filesInformationforNode)
	{
		Map<FileInformation, List<FileInformation>> map = new HashMap<>();

		FileInformation root = buildAdjacentFileMap(filesInformationforNode, map);

		LinkedHashMap<FileInformation, List<FileInformation>> linkedMap = new LinkedHashMap<>();

		fillLinkedMap(root, linkedMap, map);

		return linkedMap;
	}
	public  FileInformation buildAdjacentFileMap(Collection<FileInformation> filesInformationforNode, Map<FileInformation, List<FileInformation>> map)
	{
		FileInformation root = null;
		for(FileInformation info : filesInformationforNode)
		{
			if(info.getParentFolder() == null)
				root = info;
			else
			{
				List<FileInformation> values = map.get(info.getParentFolder());
				if(values == null)
				{
					values = new ArrayList<>();
					map.put(info.getParentFolder(), values);
				}
				values.add(info);
			}
		}
		return root;
	}
	private  void fillLinkedMap(FileInformation root, LinkedHashMap<FileInformation, List<FileInformation>> linkedMap, Map<FileInformation, List<FileInformation>> map)
	{
		List<FileInformation> values = map.get(root);
		if(values != null)
		{
			for(FileInformation info : values)
			{
				List<FileInformation> list = linkedMap.get(root);
				if(list == null)
				{
					list = new ArrayList<>();
					linkedMap.put(root, list);
				}

				if(info.isDirectory())
				{
					list.add(info);
					fillLinkedMap(info, linkedMap, map);
				}
				else
				{
					list.add(info);
				}
			}
		}else
		{
			linkedMap.put(root, new ArrayList<>());
		}
	}
	private boolean fileWithSameNameAlreadyExists(FileInformation info) {

		if(info.getFileName() != null)
		{
			String name = info.getFileName();
			String path = info.getFullPathByFileName();
			for (FileInformation added : filesAddedByUser)
			{
				if(added.getFileName() != null)
				{
					if(added.getFileName().equals(name) && (added.getFullPathByFileName().equals(path)))
						return true;
				}
			}
			if(map != null)
			{
				for (FileInformation saved : map.keySet())
				{
					List<FileInformation> children = map.get(saved);
					if(children != null)
					{
						for(FileInformation child : children)
						{
							if(path.equals(child.getFullPathByFileName()))
								return true;
						}
					}
					if(saved.getFileName() != null)
					{
						if(saved.getFullPathByFileName().equals(path))
							return true;
					}
				}
			}
		}
		return false;
	}
	public void addNewDocument() {
		containerInfo=null;
		if(!grid.getSelectedItems().isEmpty()) {

			Iterator<FileInformation> iterator = grid.getSelectedItems().iterator();
			if (iterator.hasNext()) {
				containerInfo = iterator.next();

			}
		}
		if(containerInfo == null)
			containerInfo = getRoot();
		if(containerInfo == null)
			return;
		if (containerInfo.isDirectory()) {
			browseToSelectFileToOpen();

		}
	}


	private void browseToSelectFileToOpen() {
		MultiFileMemoryBuffer memoryBuffer = new MultiFileMemoryBuffer();
		List<File> selectedFiles = Collections.synchronizedList(new ArrayList<>());
		Form form = new Form();
		TextField textField = new TextField(DMConstants.CATEGORY);
		Binder<Form> binder = new Binder<>(Form.class);
		binder.bind(textField, Form::getValue, Form::setValue).isAsRequiredEnabled();
		binder.setBean(form);

		Upload upload = new Upload(memoryBuffer);
		upload.setAcceptedFileTypes(DMConstants.ALLOWED_EXTENSIONS);
		Button uploadIcon = new Button(new Icon(VaadinIcon.PAPERCLIP));
		uploadIcon.addThemeVariants(ButtonVariant.LUMO_ICON, ButtonVariant.LUMO_TERTIARY);
		upload.setUploadButton(uploadIcon);
		upload.getElement().getStyle().set("border", "none");
		upload.getElement().getStyle().set("box-shadow", "none");
		upload.getElement().getStyle().set("padding", "0");
		Label uploadLabel = new Label("Select files");
		uploadLabel.getStyle().set("color", "gray");
		uploadLabel.getStyle().set("font-size", "var(--lumo-font-size-s)");
		uploadLabel.getStyle().set("text-align", "center");
		VerticalLayout uploadLayout = new VerticalLayout(uploadLabel, upload);
		uploadLayout.setAlignItems(Alignment.CENTER);
		uploadLayout.setSpacing(false);
		uploadLayout.setPadding(false);
		FormLayout formLayout = new FormLayout();
		formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		formLayout.add(textField, uploadLayout);
		DmDialog dialog = new DmDialog(DMConstants.UPLOAD,formLayout,DMConstants.SAVE,()-> {
			synchronized (selectedFiles) {
				if (!selectedFiles.isEmpty()) {
					binder.writeBeanIfValid(form);
					processSelectedFiles(new ArrayList<>(selectedFiles),form.getValue());
				} else {
					NotificationManager.autoCloseableErrorNotification(DMConstants.NO_FILE_UPLOADED
							, 3000);
				}
			}
		},null);
		dialog.getConfirmButton().setEnabled(false);
		textField.addValueChangeListener(listener->{
			if(textField.getValue()!=null && !"".equals(textField.getValue())&& !selectedFiles.isEmpty() )
				dialog.getConfirmButton().setEnabled(true);
		});
		upload.addSucceededListener(event -> {
			String fileName = event.getFileName();

			InputStream inputStream = memoryBuffer.getInputStream(fileName);
			if (inputStream == null) {
				NotificationManager.autoCloseableErrorNotification(DMConstants.NO_INPUT_STREAM+ fileName
						, 3000);
				return;
			}

			try {
				File tempDir = new File(System.getProperty(DMConstants.JAVA_PROPERTY));
				File tempFile = new File(tempDir, fileName);

				try (FileOutputStream outputStream = new FileOutputStream(tempFile)) {
					byte[] buffer = new byte[8192];
					int bytesRead;
					while ((bytesRead = inputStream.read(buffer)) != -1) {
						outputStream.write(buffer, 0, bytesRead);
					}
				}
				synchronized (selectedFiles) {

					selectedFiles.add(tempFile);
				}
				NotificationManager.autoCloseableSuccessNotification(DMConstants.FILE_UPLOADED,
						3000);
				if(textField.getValue()!=null && !"".equals(textField.getValue()))
					dialog.getConfirmButton().setEnabled(true);
			} catch (IOException e) {
				NotificationManager.autoCloseableErrorNotification(DMConstants.ERROR_PROCCESS+ fileName
						, 3000);
				e.printStackTrace();
			}
		});
		dialog.open();
	}


	private void processSelectedFiles(List<File> files,String category) {
		if (files == null) {
			return;
		}
		StringBuilder message = new StringBuilder();
		StringBuilder unmatchingFiles = new StringBuilder();
		StringBuilder unacceptableFiles = new StringBuilder();

		for (File file : files) {
			if (file == null) {
				continue;
			}


			if (!UploadAttachmentUtils.isValid(file)) {
				if(unmatchingFiles.length()==0)
					unmatchingFiles.append(DMConstants.UNMATCHING_FILE_EXTENSION);
				unmatchingFiles.append(file.getName()).append(" \n");
				continue;
			}

			if (!isFileSizeAcceptable(file)) {
				unacceptableFiles.append(DMConstants.FILE).append(file.getName()).append(DMConstants.FILE_SIZE);
				continue;
			}
			if (!isNameAcceptable(file)) {
				unacceptableFiles.append(DMConstants.FILE).append(file.getName()).append(DMConstants.NAME_LENGTH);
				continue;
			}
			if (isContainIllegalCharacters(file.getName())) {
				unacceptableFiles.append(DMConstants.FILE).append(file.getName()).append(DMConstants.NAME_ILLEGAL);
				continue;
			}
			FileInformation info = new FileInformation(file.getName(), containerInfo.getFullPath() + fileSeperator + file.getName(), false);
			info.setParentFolder(containerInfo);
			if (fileWithSameNameAlreadyExists(info)) {
				message.append(DMConstants.FILE_).append(info.getFileName()).append(DMConstants.FILE_EXIST);
			} else {
				info.setUserId(userID);
				info.setBytes(getFileInformationBytes(file));
				info.setNodeName(nodeName);
				info.setPossibleNodeType(nodeType);
				info.setCategory(category);
				info.setFileSize(file.length());
				info.setFileDate(LocalDateTime.now());
				filesAddedByUser.add(info);
				fileInformations.add(info);
				saveChangements();
				updatePaginationInfo();
				enableBtns();
				manageDocumentPage.updateCategory();
				grid.expand(info);


			}
		}

		if (message.length() > 0) {
			NotificationManager.autoCloseableErrorNotification(message.toString()
					, 3000);

		}

		if (unmatchingFiles.length() > 0) {
			NotificationManager.autoCloseableErrorNotification(unmatchingFiles.toString()
					, 3000);

		}

		if (!unacceptableFiles.toString().isEmpty()) {
			DmDialog dialog = new DmDialog(DMConstants.ERROR,new Span(unacceptableFiles.toString()),DMConstants.OK,null,null);

			dialog.open();
		}
	}

	private boolean isFileSizeAcceptable(File file) {
		long fileSizeInMB = (file.length() / 1024) / 1024;
		if(fileSizeInMB <= 20)
		{
			return true;
		}
		return false;
	}
	private boolean isNameAcceptable(File file) {
		String name = file.getName();
		int length = name.length();
		if(length > 256)
			return false;
		return true;

	}

	public  byte[] fileToBytes(File file) throws Exception {
		byte[] b = new byte[(int) file.length()];
		try
		{
			FileInputStream fileInputStream = new FileInputStream(file);
			fileInputStream.read(b);
			fileInputStream.close();
		}
		catch(FileNotFoundException e)
		{
			throw new Exception(e);
		}
		catch(IOException e1)
		{
			throw new Exception(e1);
		}
		return b;
	}
	private byte[] getFileInformationBytes(File file) {
		try
		{
			return fileToBytes(file);
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}
	public void deleteSelectedDocument() {
		parent = getRowContainer();
		selected =null;
		if(!grid.getSelectedItems().isEmpty()) {

			Iterator<FileInformation> iterator = grid.getSelectedItems().iterator();
			if (iterator.hasNext()) {
				selected = iterator.next();

			}
		}

		if (selected == null || parent == null || selected.equals(getRoot())) {
			return;
		}

		if (selected.isDirectory()) {
			DmDialog confirmDialog = new DmDialog(DMConstants.DELETE,
					new Span(DMConstants.DELETE_FOLDER_MESSAGE),DMConstants.DELETE,
					() -> {
						TreeDataProvider<FileInformation> dataProvider = (TreeDataProvider<FileInformation>) grid.getDataProvider();
						TreeData<FileInformation> treeData = dataProvider.getTreeData();

						parent = treeData.getParent(selected);
						performDeletion(selected, parent);
					}
					,null);
			confirmDialog.open();
		} else {
			DmDialog confirmDialog = new DmDialog(DMConstants.DELETE,
					new Span(DMConstants.CONFIRM_DELETE),DMConstants.DELETE,
					() -> performDeletion(selected, parent),null
					);
			confirmDialog.open();
		}
	}

	private void performDeletion(FileInformation selectedInfo, FileInformation parent) {

		if (selectedInfo == null) {
			return;
		}

		if (!isAuthorizedUser(selectedInfo)) {
			NotificationManager.autoCloseableErrorNotification(DMConstants.DELETE_PERMESSION
					, 3000);
			return;
		}

		filesDeletedByUser.add(selectedInfo);

		if (filesAddedByUser.contains(selectedInfo)) {
			filesAddedByUser.remove(selectedInfo);
			filesDeletedByUser.remove(selectedInfo);
		}



		if (selected != null) {
			deleteRowAndChildren(selected);
		}

		if (map != null) {
			map.forEach((key, list) -> {
				if (list != null) {
					list.remove(selectedInfo);
				}
			});
			map.remove(selectedInfo);
		}

		saveChangements();
		updatePaginationInfo();
		manageDocumentPage.updateCategory();
		enableBtns();
		NotificationManager.autoCloseableSuccessNotification(DMConstants.SUCCESS_DELETE,
				3000);
		grid.expand(parent);
	}


	private FileInformation getRowContainer() {
		FileInformation selectedRow = null;
		if(!grid.getSelectedItems().isEmpty()) {
			Iterator<FileInformation> iterator = grid.getSelectedItems().iterator();
			if (iterator.hasNext()) {
				selectedRow = iterator.next();

			}
		}
		if(selectedRow != null)
		{
			if(!selectedRow.isDirectory())
				return selectedRow;
			else
			{
				TreeDataProvider<FileInformation> dataProvider = (TreeDataProvider<FileInformation>) grid.getDataProvider();
				TreeData<FileInformation> treeData = dataProvider.getTreeData();

				FileInformation parent = treeData.getParent(selectedRow);
				if(parent != null)
					return parent;

			}
		}
		return null;
	}
	private boolean isAuthorizedUser(FileInformation fileInformation) {
		if(fileInformation == null || userID == null)
			return false;
		String userId = fileInformation.getUserId();
		if(userID.equals(userId))
			return true;
		return false;
	}

	private void deleteRowAndChildren(FileInformation selectedRow) {
		TreeDataProvider<FileInformation> dataProvider = (TreeDataProvider<FileInformation>) grid.getDataProvider();
		TreeData<FileInformation> treeData = dataProvider.getTreeData();

		if (selectedRow == null) {
			return;
		}

		if (selectedRow.isDirectory()) {
			List<FileInformation> children = treeData.getChildren(selectedRow);
			for (FileInformation child : children) {
				deleteRowAndChildren(child);
			}
		}

		treeData.removeItem(selectedRow);

		dataProvider.refreshAll();
	}
	public void viewSelectedDocument() {
		info = null;
		if(!grid.getSelectedItems().isEmpty()) {

			Iterator<FileInformation> iterator = grid.getSelectedItems().iterator();
			if (iterator.hasNext()) {
				info = iterator.next();

			}
		}
		if (info == null) {
			return;
		}

		if (info.isDirectory()) {
			NotificationManager.autoCloseableErrorNotification(DMConstants.VIEW_FOLDER
					, 3000);
			return;
		}

		if (info == null) {
			return;
		}


		UI.getCurrent().access(() -> {
			try {
				if (info.isDirectory()) {
					NotificationManager.autoCloseableErrorNotification(DMConstants.VIEW_FOLDER
							, 3000);
					return;
				}

				File file = File.createTempFile("temp-", info.getFileName());
				file.deleteOnExit();
				if (!filesAddedByUser.contains(info)) {
					byte[] bytes = documentManagementService.downLoadFileBytes(info);
					if (bytes != null) {
						bytesToFile(bytes, file);
					}
				} else {
					if (info.getBytes() != null) {
						bytesToFile(info.getBytes(), file);
					}
				}

				try {
					if (Desktop.isDesktopSupported()) {
						Desktop desktop = Desktop.getDesktop();
						if (file != null) {
							desktop.open(file);
						}
					} else {
						String os = System.getProperty("os.name").toLowerCase();
						if (os.contains("win")) {
							Runtime.getRuntime().exec(new String[]{"cmd", "/c", "start", file.getAbsolutePath()});
						} else if (os.contains("nix") || os.contains("nux")) {
							Runtime.getRuntime().exec(new String[]{"xdg-open", file.getAbsolutePath()});
						} else if (os.contains("mac")) {
							Runtime.getRuntime().exec(new String[]{"open", file.getAbsolutePath()});
						} else {
							NotificationManager.autoCloseableErrorNotification(DMConstants.UNABLE_OPEN_FILE
									, 3000);

						}
					}
				} catch (IOException e) {
					NotificationManager.autoCloseableErrorNotification(DMConstants.ERROR_OPEN_FILE + e.getMessage()
					, 3000);

				}


			} catch (Exception e) {
				NotificationManager.autoCloseableErrorNotification(DMConstants.ERROR + e.getMessage()
				, 3000);
			} finally {
			}
		});
	}
	public File bytesToFileD(byte[] bytes, File file) throws Exception {
		try (FileOutputStream fileOutputStream = new FileOutputStream(file)) {
			fileOutputStream.write(bytes);
		} catch (IOException e) {
			throw new Exception(DMConstants.ERROR_WRITE_FILE + file.getAbsolutePath(), e);
		}
		return file;
	}

	public  File bytesToFile(byte[] bytes, File f) throws Exception {
		FileOutputStream fileOutputStream;
		try
		{
			fileOutputStream = new FileOutputStream(f);
			fileOutputStream.write(bytes);
			fileOutputStream.flush();
			fileOutputStream.close();
		}
		catch(FileNotFoundException e)
		{
			throw new Exception(e);
		}
		catch(IOException e)
		{
			throw new Exception(e);
		}

		return f;

	}
	public void downloadSelectedDocument() {
		toDownload  = null;
		if(!grid.getSelectedItems().isEmpty()) {

			Iterator<FileInformation> iterator = grid.getSelectedItems().iterator();
			if (iterator.hasNext()) {
				toDownload = iterator.next();

			}
		}else {
			NotificationManager.autoCloseableErrorNotification(DMConstants.NO_FILE_IS_SELECTED_DOWNLOAD
					, 3000);
		}
		if (toDownload == null) {
			return;
		}

		if (toDownload.isDirectory()) {

			NotificationManager.autoCloseableErrorNotification(DMConstants.DOWNLOAD_FOLDER
					, 3000);
			return;
		}



		final File file = browseToSelectFileToSave(toDownload.getFileName());
		if (file == null) {
			return;
		}


		UI.getCurrent().access(() -> {
			StringBuffer message = new StringBuffer();

			try {
				if (toDownload.getBytes() != null) {
					bytesToFileD(toDownload.getBytes(), file);
				} else {
					byte[] bytes = documentManagementService.downLoadFileBytes(toDownload);
					if(bytes!=null)
						bytesToFileD(bytes, file);
				}
			} catch (Exception e) {
				message.append(e.getMessage());
			} finally {

				if (message.length() > 0) {
					NotificationManager.autoCloseableErrorNotification(DMConstants.ERROR + message.toString()
					, 3000);

				} else {
					NotificationManager.autoCloseableSuccessNotification(DMConstants.SUCCESS_DOWNLOAD,
							3000);
				}
			}
		});
	}

	public File browseToSelectFileToSave(String filename) {
		try {
			byte[] fileData = getFileData(filename);

			if (fileData == null) {

				NotificationManager.autoCloseableErrorNotification(DMConstants.EMPTY_FILE
						, 3000);
				return null;
			}

			StreamResource resource = new StreamResource(filename, () -> new ByteArrayInputStream(fileData));

			Button downloadButton = new Button(DMConstants.DOWNLOAD, event -> {
				UI.getCurrent().getPage().executeJs(
						"var link = document.createElement('a');" +
								"link.href = window.URL.createObjectURL($0);" +
								"link.download = $1;" +
								"link.click();",
								resource, filename
						);
			});

			VerticalLayout layout = new VerticalLayout();
			layout.add(downloadButton);
			UI.getCurrent().add(layout);
			return new File(filename);

		} catch (Exception e) {
			e.printStackTrace();

			NotificationManager.autoCloseableErrorNotification(DMConstants.ERROR_CREATE_FILE+ e.getMessage()
			, 3000);
			return null;
		}
	}


	private byte[] getFileData(String filename) {
		return new byte[0];
	}

}
