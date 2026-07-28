
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { EditorTypes } from '@farris/ui-datagrid-editors';
import { CalculationType, DatagridComponent, GRID_SETTINGS_HTTP } from '@farris/ui-datagrid';
import { CommonUtils } from '@farris/ui-common';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodel } from '../../viewmodels/dgmomhqybzbgdmxcomponentviewmodel';
import { Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository } from '../../models/dgmomglsczxbzbgrepository';
import { Modalcontainer6964hqyreportwindowLangService } from '../../lang/lang-pipe';

import { Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodelForm } from '../../viewmodels/form/dgmomhqybzbgdmxcomponentviewmodelform';
import { Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomhqybzbgdmxcomponentviewmodeluistate';
import { Modalcontainer6964hqyreportwindowdgmomhqybzbgdmxAddItem1Handler } from '../../viewmodels/handlers/dgmomhqybzbgdmxadditem1handler';
import { Modalcontainer6964hqyreportwindowdgmomhqybzbgdmxRemoveItem1Handler } from '../../viewmodels/handlers/dgmomhqybzbgdmxremoveitem1handler';
import { Modalcontainer6964hqyreportwindowdgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1Handler } from '../../viewmodels/handlers/dgmomhqybzbgdmxcomponentviewmodelmomcompletedquantnofieldvaluechanged1handler';
import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';

@Component({
    selector: 'app-dgmomhqybzbgdmxcomponent',
    templateUrl: './dgmomhqybzbgdmxcomponent.html',
    styleUrls: ['./dgmomhqybzbgdmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'HqyReportWindow-cjw8-component_hqyreportwindow_dgmomhqybzbgdmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository },
        Modalcontainer6964hqyreportwindowLangService,
        { provide: NAMESPACE, useValue: 'HqyReportWindow-cjw8-component_hqyreportwindow' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodelUIState },
        HqyReportWindowFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowdgmomhqybzbgdmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowdgmomhqybzbgdmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowdgmomhqybzbgdmxcomponentviewmodelmomCompletedQuantNoFieldValueChanged1Handler, multi: true },
        ]
})
export class Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomhqybzbgdmxDataGrid')
    dataGrid_dgmomhqybzbgdmxDataGrid: DatagridComponent;
    dataGrid_dgmomhqybzbgdmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer6964hqyreportwindowDgmomhqybzbgdmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6964hqyreportwindowLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private farrisGridUtils: CommonUtils,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomhqybzbgdmxDataGrid);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.dataGrid_dgmomhqybzbgdmxColumns =[
            [
                {
                    id: 'momUserName_a8653d76_0gmf',
                    field: 'momUserName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6964_hqyreportwindow_momUserName_a8653d76_0gmf", this.lang, "报工人"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'DGMOMHQYBZBGDMX.momUserName',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momUserName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'parentID':'momTeamGroup.momTeamGroup_ID','momEmployeeID.momEmployeeID':'momEmployeeId.momEmployeeId_ID'},
                            "expandLevel":-1,
                            "showNavigation": true,
                            "cascadeStatus": 'enable',
                            "multipleChoiceSeparator": ',',
                            "useNewLayout": false,
                            "enableMultiFieldSearch": false,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable": false,
                            "enableCascade": false,
                            "quickSelect": {
                                "enable": false,
                                "showItemsCount": 10,
                                "showMore": true
                            },
                            "useFavorite": true,
                            "enableFullTree": false,
                            "enableClear": true,
                            "loadTreeDataType": 'default',
                            "useTip": false,
                            "selectFirstInNav": false,
                            "loadDataWhenOpen": true,
                            "title": this.langService.transform("modalcontainer_6964_hqyreportwindow_GridField/momUserName_a8653d76_0gmf/editor/LookupEdit/momUserName_a8653d76_4g6t/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
                        }
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_ufi2',
                    field: 'momTeamGroup.momTeamGroup_MomTeamName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6964_hqyreportwindow_momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_ufi2", this.lang, "班组名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'DGMOMHQYBZBGDMX.momTeamGroup_MomTeamGroup_MomTeamName',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momTeamName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'id':'momTeamGroup.momTeamGroup','momTeamName':'momTeamGroup.momTeamGroup_MomTeamName'},
                            "expandLevel":-1,
                            "showNavigation": true,
                            "cascadeStatus": 'enable',
                            "multipleChoiceSeparator": ',',
                            "useNewLayout": false,
                            "enableMultiFieldSearch": false,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable": false,
                            "enableCascade": false,
                            "quickSelect": {
                                "enable": false,
                                "showItemsCount": 10,
                                "showMore": true
                            },
                            "useFavorite": true,
                            "enableFullTree": false,
                            "enableClear": true,
                            "loadTreeDataType": 'default',
                            "useTip": false,
                            "selectFirstInNav": false,
                            "loadDataWhenOpen": true,
                            "title": this.langService.transform("modalcontainer_6964_hqyreportwindow_GridField/momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_ufi2/editor/LookupEdit/momTeamGroup_MomTeamGroup_MomTeamName_58ece8d0_b11w/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
                        }
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: false,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momEmployeeId_MomEmployeeId_Name_7410f95f_ea5v',
                    field: 'momEmployeeId.momEmployeeId_Name',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6964_hqyreportwindow_momEmployeeId_MomEmployeeId_Name_7410f95f_ea5v", this.lang, "报工人"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'DGMOMHQYBZBGDMX.momEmployeeId_MomEmployeeId_Name',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'name',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'id':'momEmployeeId.momEmployeeId','name':'momEmployeeId.momEmployeeId_Name'},
                            "expandLevel":-1,
                            "showNavigation": true,
                            "cascadeStatus": 'enable',
                            "multipleChoiceSeparator": ',',
                            "useNewLayout": false,
                            "enableMultiFieldSearch": false,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable": false,
                            "enableCascade": false,
                            "quickSelect": {
                                "enable": false,
                                "showItemsCount": 10,
                                "showMore": true
                            },
                            "useFavorite": true,
                            "enableFullTree": false,
                            "enableClear": true,
                            "loadTreeDataType": 'default',
                            "useTip": false,
                            "selectFirstInNav": false,
                            "loadDataWhenOpen": true,
                            "title": this.langService.transform("modalcontainer_6964_hqyreportwindow_GridField/momEmployeeId_MomEmployeeId_Name_7410f95f_ea5v/editor/LookupEdit/momEmployeeId_MomEmployeeId_Name_7410f95f_o54c/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
                        }
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: false,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momCompletedQuantNo_d5c0b292_4h9a',
                    field: 'momCompletedQuantNo',
                    width: 120,
                    title: this.langService.transform("modalcontainer_6964_hqyreportwindow_momCompletedQuantNo_d5c0b292_4h9a", this.lang, "完工数量"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momCompletedQuantNo_d5c0b292_lvyi","title":"完工数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
                    },
                    sortable: true,
                    footer: {
                
                        options: {
                    
                        },
                    },
                    groupFooter: {
                
                        options: {
                    
                        },
                        formatter: {"type":"none"},
                    },
                    readonly: false,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomhqybzbgdmxColumns= this.dataGrid_dgmomhqybzbgdmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomhqybzbgdmxColumns";
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.farrisGridUtils = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    dataGrid_dgmomhqybzbgdmxlineNumberTitle = this.langService.transform("modalcontainer_6964_hqyreportwindow_DataGrid/dataGrid_dgmomhqybzbgdmx/lineNumberTitle", this.lang, "");
}