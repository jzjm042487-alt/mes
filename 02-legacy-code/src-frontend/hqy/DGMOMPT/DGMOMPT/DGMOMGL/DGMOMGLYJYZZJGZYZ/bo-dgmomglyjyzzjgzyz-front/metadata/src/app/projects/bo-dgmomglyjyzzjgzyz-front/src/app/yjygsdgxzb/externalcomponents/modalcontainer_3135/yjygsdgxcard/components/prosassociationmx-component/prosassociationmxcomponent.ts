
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

import { Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodel } from '../../viewmodels/prosassociationmxcomponentviewmodel';
import { Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository } from '../../models/dgmomglyjygsdgxrepository';
import { Modalcontainer3135yjygsdgxcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodelForm } from '../../viewmodels/form/prosassociationmxcomponentviewmodelform';
import { Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodelUIState } from '../../viewmodels/uistate/prosassociationmxcomponentviewmodeluistate';
import { Modalcontainer3135yjygsdgxcardprosassociationmxAddItem1Handler } from '../../viewmodels/handlers/prosassociationmxadditem1handler';
import { Modalcontainer3135yjygsdgxcardprosassociationmxRemoveItem1Handler } from '../../viewmodels/handlers/prosassociationmxremoveitem1handler';
import { Modalcontainer3135yjygsdgxcardrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';

@Component({
    selector: 'app-prosassociationmxcomponent',
    templateUrl: './prosassociationmxcomponent.html',
    styleUrls: ['./prosassociationmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'yjygsdgxcard-lopk-component_yjygsdgxcard_prosassociationmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository },
        Modalcontainer3135yjygsdgxcardLangService,
        { provide: NAMESPACE, useValue: 'yjygsdgxcard-lopk-component_yjygsdgxcard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3135yjygsdgxcardprosassociationmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3135yjygsdgxcardprosassociationmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3135yjygsdgxcardrootviewmodelbatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer3135yjygsdgxcardProsassociationmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_prosassociationmxDataGrid')
    dataGrid_prosassociationmxDataGrid: DatagridComponent;
    dataGrid_prosassociationmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer3135yjygsdgxcardProsassociationmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3135yjygsdgxcardLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_prosassociationmxDataGrid);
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
        this.dataGrid_prosassociationmxColumns =[
            [
                {
                    id: 'standardProcessName_2e18a58c_ffrl',
                    field: 'standardProcessName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3135_yjygsdgxcard_standardProcessName_2e18a58c_ffrl", this.lang, "标准工序名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'prosassociationmx.standardProcessName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": false,
                            "textField": 'momProcessName',
                            "valueField": 'momProcessName',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'standardProcess','momProcessName':'standardProcessName','momProcessCode':'standardProcessCode'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_3135_yjygsdgxcard_GridField/standardProcessName_2e18a58c_ffrl/editor/LookupEdit/standardProcessName_2e18a58c_1b3j/dialogTitle", this.lang, "标准工序名称"),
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
                    id: 'standardProcessCode_89488133_1x76',
                    field: 'standardProcessCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3135_yjygsdgxcard_standardProcessCode_89488133_1x76", this.lang, "标准工序编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"standardProcessCode_89488133_wmx4","title":"标准工序编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":3600}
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'distributionRatio_c539a896_c642',
                    field: 'distributionRatio',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3135_yjygsdgxcard_distributionRatio_c539a896_c642", this.lang, "分配比例"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"distributionRatio_c539a896_0fmg","title":"分配比例","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                }
            ]
        ]; 
        this.viewModel.dataGrid_prosassociationmxColumns= this.dataGrid_prosassociationmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_prosassociationmxColumns";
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
    dataGrid_prosassociationmxlineNumberTitle = this.langService.transform("modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_prosassociationmx/lineNumberTitle", this.lang, "");
}