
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

import { Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodel } from '../../viewmodels/dgmomglcjgxwhscomponentviewmodel';
import { Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHRepository } from '../../models/dgmomglhqysymcjgxwhrepository';
import { Modalcontainer3991workprocessmaincardLangService } from '../../lang/lang-pipe';

import { Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodelForm } from '../../viewmodels/form/dgmomglcjgxwhscomponentviewmodelform';
import { Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglcjgxwhscomponentviewmodeluistate';
import { Modalcontainer3991workprocessmaincarddgmomglcjgxwhsAddItem1Handler } from '../../viewmodels/handlers/dgmomglcjgxwhsadditem1handler';
import { Modalcontainer3991workprocessmaincarddgmomglcjgxwhsRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglcjgxwhsremoveitem1handler';
import { Modalcontainer3991workprocessmaincardrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';

@Component({
    selector: 'app-dgmomglcjgxwhscomponent',
    templateUrl: './dgmomglcjgxwhscomponent.html',
    styleUrls: ['./dgmomglcjgxwhscomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'WorkProcessmainCard-h3mn-component_workprocessmaincard_dgmomglcjgxwhs-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3991workprocessmaincardDGMOMGLHQYSYMCJGXWHRepository },
        Modalcontainer3991workprocessmaincardLangService,
        { provide: NAMESPACE, useValue: 'WorkProcessmainCard-h3mn-component_workprocessmaincard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincarddgmomglcjgxwhsAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincarddgmomglcjgxwhsRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3991workprocessmaincardrootviewmodelbatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglcjgxwhsDataGrid')
    dataGrid_dgmomglcjgxwhsDataGrid: DatagridComponent;
    dataGrid_dgmomglcjgxwhsColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer3991workprocessmaincardDgmomglcjgxwhsComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3991workprocessmaincardLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglcjgxwhsDataGrid);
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
        this.dataGrid_dgmomglcjgxwhsColumns =[
            [
                {
                    id: 'standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03',
                    field: 'standArdWH.standArdWH_MomProcessName',
                    width: 150,
                    title: this.langService.transform("modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03", this.lang, "工序名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momProcessName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":"undefined",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03/editor/LookupEdit/standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me/dialogTitle", this.lang, "工序名称"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "enableClear": true,
                            "isRecordSize": false
        }
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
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
                    id: 'standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci',
                    field: 'standArdWH.standArdWH_MomProcessCode',
                    width: 150,
                    title: this.langService.transform("modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci", this.lang, "工序编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLCJGXWHS.standArdWH_StandArdWH_MomProcessCode',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momProcessCode',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'standArdWH.standArdWH','momProcessCode':'standArdWH.standArdWH_MomProcessCode','momProcessName':'standArdWH.standArdWH_MomProcessName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":"undefined",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/LookupEdit/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h/dialogTitle", this.lang, "工序编码"),
                            "nosearch": false,
                            "showHeader": true,
                            "autoWidth": true,
                            "context": {
                                "enableExtendLoadMethod":true
                            },
                            "enableClear": true,
                            "isRecordSize": false
        }
                    },
                    sortable: true,
                    validators: [{"type":"required","message":"该字段不能为空！"}],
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
        this.viewModel.dataGrid_dgmomglcjgxwhsColumns= this.dataGrid_dgmomglcjgxwhsColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglcjgxwhsColumns";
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
    dataGrid_dgmomglcjgxwhslineNumberTitle = this.langService.transform("modalcontainer_3991_workprocessmaincard_DataGrid/dataGrid_dgmomglcjgxwhs/lineNumberTitle", this.lang, "");
}