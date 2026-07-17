import '@polymer/polymer/lib/elements/custom-style.js';

const $_documentContainer = document.createElement('template');



$_documentContainer.innerHTML = `<dom-module id="nepfn-login-overlay-theme" theme-for="vaadin-login-overlay-wrapper">
  <template>
    <style>
      [part="overlay"]{
      	background: #42587e; 
      }
      
      [part="brand"] {      	
      	background: background: var(--lumo-base-color) linear-gradient(var(--lumo-tint-5pct), var(--lumo-tint-5pct));
        background-image: url(./images/nuiva-logo-login.png);
        background-size: contain;
        background-repeat: no-repeat;
        min-height: calc(var(--lumo-size-xs) * 6);
        /* padding:0; */
        /* spacing:0; */ 
      }
      
      [part="description"] {        
      	color: #5B7AAF;
      	font-weight: bold;
      	/* font-family: sans-serif; */
      	font-size: var(--lumo-font-size-l);
      	
      } 
     
    </style>
  </template>
</dom-module>

<dom-module id="nepfn-login-form-theme" theme-for="vaadin-login-form-wrapper">
  <template>
    <style>     
      [part="form-title"] {     
        color: #42587e;
        font-size: var(--lumo-font-size-l);
      }
    </style>
  </template>
</dom-module>

<dom-module id="nep-vaadin-crud-theme" theme-for="vaadin-crud">
  <template>
    <style>
		:host(.crud-split-view) [part~="toolbar"] {
          order: -1;
        }
		
		[part~="toolbar"] {
          padding: var(--lumo-space-xs) var(--lumo-space-xs);
        }

		:host(.crud-no-toolbar) [part~="toolbar"] {
		  display: none;
        }
		

    </style>
  </template>
</dom-module>
<dom-module id="nepfn-menu-theme" theme-for="vaadin-context-menu-overlay">
  <template>
    <style>
		[part~="content"] {
         background-color: #92b6db;
		 --lumo-primary-color: #92b6db;
		 color:white;
		 font-weight:bold;
        }
    </style>
  </template>
</dom-module>

<dom-module id="nepfn-menu-bar" theme-for="vaadin-menu-bar">
  <template>
    <style>
      [part$="button"]{
		--lumo-clickable-cursor: pointer;
	     cursor: var(--lumo-clickable-cursor);
	   }	  
    </style>
  </template>
</dom-module>

<dom-module id="my-dialog-customizations" theme-for="vaadin-dialog-overlay">
  <template>
    <style>
	  :host([theme~="custom-dialog"]) [part="overlay"] {
	    border: 1px solid #007dc3;
	    width: 50%;
		height: 50%;
	  }
	  	  :host([theme~="custom-dialog"]) [part="content"] {
	    padding: 5px;
	  }
	</style>
  </template>
</dom-module>
 <custom-style> 
   <style > 
  
   html{ 
     font-size: var(--lumo-font-size-s);  
    --lumo-primary-color: #007dc3;
   } 

.v-loading-indicator {
	--lumo-primary-color: #D0DFEF;
}

.crud-split-view [part="toolbar"]{
	order: -1;
}

.my-grid {
	font-size: 11pt;
	padding-left: 0;
	padding-right: 0;
	padding-top: 0;
	padding-bottom: 0;
	margin:0;
}

.total-span{	
	font-size: 11pt;
	font-weight: bold;
	padding-right: 2em;
}

.footer{
	
	font-size: 8pt;
	bottom: 1px;
}

.my-Cell {
	font-size: 12pt;
	background-color: #D0DFEF;
	color: black; 
	border : 1px solid black;
}

.bold{
	font-weight: bold;
}

.my-Border {
	font-size: 10pt;
	border : 1px solid black;
}

 .login-general { 
 	color: white; /* color of text */ 
 	background: #42587e; 
	font-weight: bold; 
 	border-bottom: solid 3px #a9b3ba; 
	padding-top: 10px; 
 } 
 

 .login-box { 
	
 } 

 .login-logo { 
	text-align: center; 
 	background-image: url("./images/mobinets_logo_small.jpg"); 	 
 	background-repeat: no-repeat; 
 	background-position: center; 
 	background-color: white; 
 } 
 .login-field {	 
 	min-height: 30px; 
 	width: 250px; 
 	margin-left: 10px; 
 	border: solid 1px transparent; 
 	-moz-border-radius: 4px; 
 	-webkit-border-radius: 4px; 
 	z-index: 1; 
 } 
 
 .login-field-caption { 
 	line-height: 200% 
 } 

 /* 'Log in' Button */ 
 .login-button { 
 	text-align: center; 
 	line-height: 200%; 
 	margin-left: 10px; 
 	float: right; 
 	width: 80px; 
 	height: 30px; 
 	color: blue; 
 	font-size: 14px; 
 	background-color: #55ba49; 
 	border: solid 1px transparent; 
 	font-weight: bold; 
 	cursor: pointer; 
 	-moz-border-radius: 4px; 
	-webkit-border-radius: 4px; 
 } 

.button-close-ucmdb-abstract-page {
	color: #FF0000;
	margin: 0px;
	padding: 1px;
}

.button-close-ucmdb-abstract-sub-page{
	color: #FF0000;
	margin: 0px;
	padding: 1px;
}
 .login-button:hover { 
 	background-color: #86e379; 
 }
 
.drawer-toggle-ucmdb-main-menu-bar{
	color: #FFFFFF;
	margin-top: 6px;
	border: 1px solid #E6EAEE
}

.logout-ucmdb-main-menu-bar{
	background-color: transparent;
}

.dark-mode-toggle-ucmdb-main-menu-bar{
	background: transparent;
}

.home-ucmdb-main-menu-bar{
	background-color: transparent;
}
.buttons-ucmdb-main-menu-bar{
	margin-left: auto;
	background-color: transparent;
}
.menu-ucmdb-main-menu-bar{
	margin-top: 6px;
}
.cog-icon-ucmdb-main-menu-barcog-icon{
	color: red;
}
.menuBar-ucmdb-main-menu-bar{
	background-color: transparent;
	margin-top: 7px;
}
.inv-ucmdb-main-menu-bar{
	 color: #FFFFFF !important;
}
.statEl-ucmdb-main-menu-bar{
	color: #FFFFFF;
}

.selectVersion-ucmdb-main-menu-bar{
	margin: 6px;
	margin-left: 20px;
}

.viewTitle-ucmdb-main-menu-bar{
	margin-bottom: auto;
	margin-top: auto;
	margin-right: auto;
	margin-left: 1em;
	color: white;
}

.viewTitle-ucmdb-main-menu-bar{
	margin-bottom: 0.3em;
	margin-top: auto;
	margin-right: 0.5em;
	text-align: justify;
	color: #FFFFFF;
	font-weight: bold;
	font-size: 1em;
	font-style: italic;
	line-height: 1.2;
	padding-left: 0.5em;
}
.image-ucmdb-main-menu-bar{
	margin-top: auto;
	margin-bottom: auto;
}
.buttonsLayout-ucmdb-command-instance-page{
	padding: 0;
	margin: 0;
}
.editButton-ucmdb-command-instance-page{
	margin: 0;
}
.deleteButton-ucmdb-command-instance-page{
	margin: 0;
}
.addCommandInstance-ucmdb-command-instance-page{
	margin-top: 0;
}

CommandInstancePage-ucmdb-command-instance-page{
	margin-top: 0;
}

OpenNEConfigurationPage-ucmdb-command-instance-page{
	margin-top: 0;
}

.formContainer-ucmdb-command-instance-page{
	border: 1px solid #ccc; 
	padding: 1em;
	border-radius: 5px;
}
vaadin-context-menu-item{
	--lumo-clickable-cursor: pointer;
     cursor: var(--lumo-clickable-cursor);
}

 .menubar{
	background-color: #92b6db;
	--lumo-primary-color: #92b6db;
	color:white;
	font-weight:bold;	
 }

#toggleButton{
	--lumo-clickable-cursor: pointer;
	cursor: var(--lumo-clickable-cursor);
}

[role=button]{
	--lumo-clickable-cursor: pointer;
	cursor: var(--lumo-clickable-cursor);
}
.header-style{
		font-size: 16px;
		font-weight: bold;
		color: var(--lumo-primary-text-color);
}
.srd-milestone-tabs{
	margin-top: 0;
	background: #EFEFEF;
	width: 100%;
}

.srd-task-completed {
	background-color: green;
	border: solid 3px;
	border-color: green;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-assigned {
	background-color: yellow;
	border: solid 3px;
	border-color: yellow;
	color: black;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-not-assigned {
	background-color: red;
	border: solid 3px;
	border-color: red;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-approved {
	background-color: green;
	border: solid 3px;
	border-color: green;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-rejected {
	background-color: red;
	border: solid 3px;
	border-color: red;
	color: white;
	border-radius: 6px;
	font-size: 12px;
}

.srd-task-grid {
	background-color: white;
	color: black;
	font-size: 12px;
}

.srd-task-grid {
	background-color: white;
	color: black;
	font-size: 12px;
}
.srd-logged-user {
	background: background: var(--lumo-base-color) linear-gradient(var(--lumo-tint-5pct), var(--lumo-tint-5pct));
  	color: white;
  	font-weight: bold;
  	font-size: var(--lumo-font-size-l);
	display: inline-flex;
    align-items: center;
}
.filter-layout {
	margin-bottom: 30px;
	background: var(--lumo-contrast-5pct);
	padding: 10px;
}
.service-layout{
display: inline-block;
flex-wrap: wrap;
}
.service-title{
	margin: 10px;
}
.service-items {
 	margin: 5px;
	padding: 5px;
	color: var(--lumo-primary-text-color);
 	font-size: var(--lumo-font-size-s);
	background-color: var(--lumo-shade-5pct);
	border-radius: var(--lumo-border-radius-s);
}
.margin-left-item {
	margin-left: auto;
}
.close-btn {
	margin-left: auto;
	margin-top: 0;
}

.dashboard-item {
    margin-bottom: 10px; /* Adjust margin between dashboard items */
}

/* Responsive adjustments */
@media screen and (max-width: 600px) {
    .dashboard-item {
        margin-bottom: 10px; 
    }
}

.inv_page_tab{
	width : 100% ;
}
::-webkit-scrollbar-thumb {
    min-width: 10px; /* Change to your desired width */
    min-height: 10px; /* Change to your desired height */
}
.selected-menu-item {
    font-size: 18px;
    font-weight: bold;
}

:host(:not([theme~='dark'])) .dark-icon {
    color: black !important;
}

:host([theme~='dark']) .light-icon {
    color: white !important;
}

.light {
    background-color:  var(--lumo-primary-color);

}

.dark {
    background-color: #2C405C; 
}

.lightImage{
	background-image: url(./images/nuiva.png);
        background-size: contain;
        background-repeat: no-repeat; 
}

.darkImage{
	background-image: url(./images/nuiva-white.png);
        background-size: contain;
        background-repeat: no-repeat; 
}
.status-active {
    background-color: green;
    color: white;
}

 .status-inactive {
    background-color: red;
    color: white;
}

.status-inactive {
    background-color: red;
    color: white;
}
.lat-long-label-color {
color : #808080	
}
.margin-top-10 {
	margin-top:10px;
}
.margin-left-10 {
margin-left:10px;
}

.verticalLayout-resize {
	padding : 1px;
	padding-left : 0px;
	padding-right : 0px;
}

.actions-layout {
	background : #DFDFDE;
	margin-top : 2px;
	border : 2px solid #E6EAEE;
	width : calc(100%);
	color : black;
	padding : 1px;
	height:33px;
	
}
.color-red {
	color : red;
}

.v-text-field.invalid {
    border: 2px solid red;
}

.v-text-field.invalid .v-text-field-error {
    color: red;
    font-size: 0.9em;
}

.menu-item span {
    transition: border-bottom 0.3s ease;
}

.menu-item span:hover {
    border-bottom: 2px solid white;
}
.page-sticky-tabs {
    position: sticky;
    top: 0;
    z-index: 20; /* Ensure it stays above other content */
    background-color: var(--lumo-contrast-10pct);
    margin-top: 0.5rem;
   }
.sticky-sub-tabs {
    position: sticky;
    top: 20px; /* Adjust this value based on the height of .main-tabs */
    z-index: 10;
    background-color: white; /* Different color to distinguish */
    border-bottom: 1px solid #ccc;
  }
.margin-0 {
	margin : 0px ;
}
.padding_left_0 {
	padding-left : 0px ;
}
.padding_right_0 {
	padding-right : 0px ;
}
.padding_top_0 {
	padding-top : 0px ;
}
.padding_0 {
	padding : 0px ;
}
#ucmdb-form-header-layout{
	background-color: #F3F4F5;
}

.dashboard-row-card {
    border: 1px solid var(--lumo-contrast-10pct);
    border-radius: 10%;
    padding: 1%;
    width: 14%;
    min-width: 120px;
    background-color: ar(--lumo-base-color);
    box-shadow: 0 0.5% 1.5% rgba(0, 0, 0, 0.05);
    margin-right: 1%;
	margin-left: 1%;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
	transition: all 0.3s ease;
}

.dashboard-row-card:hover { 
	background-color: var(--lumo-contrast-10pct);
    transform: translateY(-4px); 
    box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);
}

.dashboard-row-icon-wrapper {
    width: 40px;              
    height: 40px;
    display: flex;            
    align-items: center;      
    justify-content: center;  
    border-radius: 12px;      
}


:root {
  --lumo-purple-color: #9333ea;
  --lumo-purple-color-10pct: #f3e8ff;

  --lumo-mustard-color: #d97706;
  --lumo-mustard-color-10pct: #fef3c7;

  --lumo-dark-blue-color: #1e3a8a;
  --lumo-dark-blue-color-10pct: #e0f2fe;

  --lumo-teal-color: #0d9488;
  --lumo-teal-color-10pct: #ccfbf1;
}

body[theme~="dark"] {
--lumo-purple-color: #a78bfa;                   
  --lumo-purple-color-10pct: rgba(167, 139, 250, 0.1);

  --lumo-mustard-color: #facc15;       
  --lumo-mustard-color-10pct: rgba(250, 204, 21, 0.1);

  --lumo-dark-blue-color: #60a5fa;
  --lumo-dark-blue-color-10pct: #1e293b;

  --lumo-teal-color: #5eead4;
  --lumo-teal-color-10pct: #134e4a;
}


/* RAN - Blue (already in Lumo) */
.dashboard-row-icon-wrapper.ran {
  background-color: var(--lumo-primary-color-10pct);
}
.dashboard-row-icon-wrapper.ran .dashboard-row-icon {
  color: var(--lumo-primary-color);
}

/* IP - Green (already in Lumo) */
.dashboard-row-icon-wrapper.ip {
  background-color: var(--lumo-success-color-10pct);
}
.dashboard-row-icon-wrapper.ip .dashboard-row-icon {
  color: var(--lumo-success-color);
}

/* SDH - Purple */
.dashboard-row-icon-wrapper.sdh {
  background-color: var(--lumo-purple-color-10pct);
}
.dashboard-row-icon-wrapper.sdh .dashboard-row-icon {
  color: var(--lumo-purple-color);
}

/* CORE - Red (already in Lumo) */
.dashboard-row-icon-wrapper.core {
  background-color: var(--lumo-error-color-10pct);
}
.dashboard-row-icon-wrapper.core .dashboard-row-icon {
  color: var(--lumo-error-color);
}

/* Fixed - Mustard Yellow */
.dashboard-row-icon-wrapper.fixed {
  background-color: var(--lumo-mustard-color-10pct);
}
.dashboard-row-icon-wrapper.fixed .dashboard-row-icon {
  color: var(--lumo-mustard-color);
}

/* MW - Dark Blue */
.dashboard-row-icon-wrapper.mw {
  background-color: var(--lumo-dark-blue-color-10pct);
}
.dashboard-row-icon-wrapper.mw .dashboard-row-icon {
  color: var(--lumo-dark-blue-color);
}

/* WDM - Teal */
.dashboard-row-icon-wrapper.wdm {
  background-color: var(--lumo-teal-color-10pct);
}
.dashboard-row-icon-wrapper.wdm .dashboard-row-icon {
  color: var(--lumo-teal-color);
}




.dashboard-row-icon {
    font-size: 20px;          
    line-height: 1;           
}


.dashboard-row-value {
    font-size: 2em;
    font-weight: bold;
	
}
.dashboard-row-title {
    font-size: 1em;
	color: var(--lumo-secondary-text-color);
}

.stat-card { 
    transition: all 0.3s ease; 
}
.stat-card:hover { 
    transform: translateY(-4px); 
    box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);
}

.border-resize {
	background-color: var(--lumo-base-color);
	border-radius: 16px;
}

.kpi-layout {
    background-color: var(--lumo-base-color);
    border: 2px solid var(--lumo-contrast-10pct);
    border-radius: 16px;
    width: 100%;
    padding: var(--lumo-space-m);
}

.kpi-title {
    font-size: var(--lumo-font-size-m);
    font-weight: 600;
}

.kpi-row-layout {
    display: flex;
    justify-content: space-between;
    align-items: center;
    width: 100%;
}

.kpi-icon-wrapper {
    width: 40px;    
    height: 40px;   
    padding: 8px;  
    border-radius: 12px; 
    display: flex;
    align-items: center;
    justify-content: center;
    background-color: var(--lumo-contrast-10pct);
}

.kpi-icon-wrapper.active {
    background-color: var(--lumo-success-color-10pct);
}


.kpi-value {
    font-size: 2.5em;
    font-weight: bold;
    margin: 0;
}

.kpi-value.active {
    color: #2ecc40;
}
.kpi-icon {
    font-size: 24px; /* default size */
}

.kpi-icon.grey {
    color: var(--lumo-contrast-70pct); /* grey */
}

.kpi-icon.green {
    color: #2ecc40; /* green */
}

.kpi-subtitle {
    font-size: var(--lumo-font-size-m);
    color: var(--lumo-contrast-60pct); /* grey */
}

.accordion-icon {
    font-size: 14px;
}

.accordion-icon.blue {
    color: var(--lumo-primary-color);
}

.accordion-icon.grey {
    color: var(--lumo-contrast-50pct); 
}

.button-icon {
    color: var(--lumo-contrast-50pct); 
    font-size: 16px;
    margin-right: 6px;
}

.grid-menu-button {
   background-color: transparent;
}

.grid-menu-content {
    display: grid;
    grid-template-columns: repeat(3, 80px);
    gap: 10px;
    padding: 10px;
	background-color: var(--lumo-base-color);
}

.grid-menu-item {
    color: var(--lumo-body-text-color);
    width: 80px;
    cursor: pointer;
    border-radius: 8px;
    padding: 8px;
    transition: background 0.2s;
    text-align: center;
}

.grid-menu-item:hover {
    background: var(--lumo-contrast-10pct);
}

.grid-menu-item .fa-solid {
    color: var(--lumo-primary-color);
    font-size: 26px;
}

.grid-menu-overlay {
    background-color: var(--lumo-contrast-5pct);
    border-radius: 12px;
    box-shadow: var(--lumo-box-shadow-m);
    padding: 10px;
}

.grid-menu-overlay-below {
    margin-top: var(--lumo-space-m);
    top: 100% !important; 
    background-color: var(--lumo-contrast-5pct);
    border-radius: 12px;
    box-shadow: var(--lumo-box-shadow-m);
    padding: 10px;
}


.breadcrumb {
  font-size: 14px;
  align-items: center;
  margin-top: 8px;
}

.breadcrumb-item {
  margin: 0;
  padding: 0 10px	;
  margin-left: 5px;
}

.breadcrumb-link {
 	color: var(--lumo-contrast-70pct);
}

.breadcrumb-link:hover {
	color: var(--lumo-primary-color);
}

.breadcrumb-item.active {
  	 font-weight: bold;
	 color: var(--lumo-contrast-70pct);
}

.breadcrumb-separator {
  color: var(--lumo-contrast-70pct);
}

vaadin-vertical-layout#content-container {
  padding: 0;
  margin-top: auto;

}

vaadin-horizontal-layout#breadcrumb-bar{
  padding: 0;
  margin-top: auto;	
}
.csv-title-bar{
	background: #DFDFDE
    border:2px solid #E6EAEE;
    color : black;
}
/* Style du conteneur de la popup */
.generic-copy-config-dialog {
    /* Augmentation de la largeur minimale et maximale */
    min-width: 600px; 
    max-width: 800px;
    width: 70vw; /* Utilise 70% de la largeur de l'écran si nécessaire */
}
/* Titre principal */
.header-title {
    margin: 0;
    font-size: var(--lumo-font-size-xl);
    color: var(--lumo-primary-text-color);
    border-bottom: 1px solid var(--lumo-contrast-10pct);
    padding-bottom: var(--lumo-space-s);
}

/* Zone de contenu */
.dialog-body {
    background-color: var(--lumo-contrast-5pct);
    border-radius: var(--lumo-border-radius-m);
    padding: var(--lumo-space-m) !important;
}

/* Zone de défilement des cases à cocher */
.checkbox-scroller {
    background: white;
    border: 1px solid var(--lumo-contrast-20pct);
    border-radius: var(--lumo-border-radius-s);
    margin-top: var(--lumo-space-s);
    box-shadow: inset 0 1px 3px rgba(0,0,0,0.1);
}

/* Pied de page */
.dialog-footer {
    padding-top: var(--lumo-space-m);
    margin-top: auto;
}

/* Style des items dans la liste */
.checkbox-scroller [part="label"] {
    font-size: var(--lumo-font-size-s);
}
/* Conteneur principal du port */
.odf-port-slot {
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 10px;
}

/* Conteneur des cercles pour gérer le chevauchement */
.circles-container {
    display: flex;
    justify-content: center;
    align-items: center;
    margin-bottom: 4px;
}

/* Style de base des cercles (Style Gris de l'image) */
.port-circle {
    width: 28px;
    height: 28px;
    border: 1px solid #555;
    border-radius: 50%;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 11px;
    font-weight: bold;
    background-color: #d3d3d3; /* Gris clair par défaut */
    color: #333;
    position: relative;
    transition: background-color 0.2s;
}

/* Effet de chevauchement : On décale le cercle F sur le cercle B */
.circle-front {
    margin-left: -10px; 
    z-index: 2;
}

.circle-back {
    z-index: 1;
}

/* Couleurs quand les ports sont connectés (Optionnel selon vos besoins) */
.connected-back { background-color: #b0b0b0; }
.connected-front { background-color: #b0b0b0; }

/* Labels sous les cercles (1-1, 1-2...) */
.port-label {
    font-size: 11px;
    font-weight: 500;
    color: #000;
}

/* Style des indices de lignes (Header Row) */
.row-index-label {
    font-weight: bold;
    color: #333;
}
</style> 
</custom-style>`;


document.head.appendChild($_documentContainer.content);
