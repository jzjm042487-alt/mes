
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

import { DataGridComponentViewmodel } from '../../viewmodels/datagridcomponentviewmodel';
import { DGMOMGLHQYSYGXCNRepository } from '../../models/dgmomglhqysygxcnrepository';
import { LangService } from '../../lang/lang-pipe';

import { DataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { DataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { rootviewmodelopenBatchEditDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopenbatcheditdialog1handler';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYSYGXCNRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: DataGridComponentViewmodelForm },
        { provide: UIState, useClass: DataGridComponentViewmodelUIState },
        { provide: ViewModel, useClass: DataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: ChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenBatchEditDialog1Handler, multi: true },
        ]
})
export class DataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: DataGridComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: LangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGridDataGrid);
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
        this.dataGridColumns =[
            [
                {
                    id: 'momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16',
                    field: 'momMaterialnew.momMaterialnew_MomMaterialQuality',
                    width: 120,
                    title: this.langService.transform("momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16", this.lang, "材质"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLHQYSYGXCN.momMaterialnew_MomMaterialnew_MomMaterialQuality',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialQuality',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momMaterialnew.momMaterialnew','momMaterialQuality':'momMaterialnew.momMaterialnew_MomMaterialQuality'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":"undefined",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_5i16/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_b64ce6e9_k93r/dialogTitle", this.lang, "材质"),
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
                    id: 'momLowerLimitWallThickness_3f4f0b72_rbfu',
                    field: 'momLowerLimitWallThickness',
                    width: 120,
                    title: this.langService.transform("momLowerLimitWallThickness_3f4f0b72_rbfu", this.lang, "壁厚下限值"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momLowerLimitWallThickness_3f4f0b72_yweq","title":"壁厚下限值","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                },
                {
                    id: 'momLowerLimitOperator_cd6c41b6_u0k1',
                    field: 'momLowerLimitOperator',
                    width: 120,
                    title: this.langService.transform("momLowerLimitOperator_cd6c41b6_u0k1", this.lang, "壁厚下限值比较符"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momLowerLimitOperator_cd6c41b6_z9lc","title":"壁厚下限值比较符","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("GridField/momLowerLimitOperator_cd6c41b6_u0k1/enumData/0", this.lang, ">")},{"value": "1","name": this.langService.transform("GridField/momLowerLimitOperator_cd6c41b6_u0k1/enumData/1", this.lang, "≥")}],"autoWidth":true,"showDisabledItem":true}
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
                    formatter: 
                    {
                        "type": "enum",
                        "options":
                        {
                            "valueField": "value",
                            "textField": "name",
                            "data": [
                                {
                                    "value": "0",
                                    "name": this.langService.transform("GridField/momLowerLimitOperator_cd6c41b6_u0k1/enumData/0", this.lang, ">")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momLowerLimitOperator_cd6c41b6_u0k1/enumData/1", this.lang, "≥")
                                }]
                        }
                    }
                },
                {
                    id: 'momUpperLimitWallThickness_07f372aa_giry',
                    field: 'momUpperLimitWallThickness',
                    width: 120,
                    title: this.langService.transform("momUpperLimitWallThickness_07f372aa_giry", this.lang, "壁厚上限值"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momUpperLimitWallThickness_07f372aa_c6d1","title":"壁厚上限值","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                },
                {
                    id: 'momUpperLimitOperator_ebbb113e_czmu',
                    field: 'momUpperLimitOperator',
                    width: 120,
                    title: this.langService.transform("momUpperLimitOperator_ebbb113e_czmu", this.lang, "壁厚上限值比较符"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momUpperLimitOperator_ebbb113e_8ng0","title":"壁厚上限值比较符","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("GridField/momUpperLimitOperator_ebbb113e_czmu/enumData/0", this.lang, "<")},{"value": "1","name": this.langService.transform("GridField/momUpperLimitOperator_ebbb113e_czmu/enumData/1", this.lang, "≤")}],"autoWidth":true,"showDisabledItem":true}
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
                    formatter: 
                    {
                        "type": "enum",
                        "options":
                        {
                            "valueField": "value",
                            "textField": "name",
                            "data": [
                                {
                                    "value": "0",
                                    "name": this.langService.transform("GridField/momUpperLimitOperator_ebbb113e_czmu/enumData/0", this.lang, "<")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momUpperLimitOperator_ebbb113e_czmu/enumData/1", this.lang, "≤")
                                }]
                        }
                    }
                },
                {
                    id: 'momWaterPressureScreenNo_cdbb2ab2_21rd',
                    field: 'momWaterPressureScreenNo',
                    width: 120,
                    title: this.langService.transform("momWaterPressureScreenNo_cdbb2ab2_21rd", this.lang, "每日可水压屏数"),
                    dataType: 'NumericBox',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momWaterPressureScreenNo_cdbb2ab2_633y","title":"每日可水压屏数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":null,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
        this.viewModel.dataGridColumns= this.dataGridColumns;
        this.viewModel.dataGridColumnsName= "dataGridColumns";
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
    SectiondatagridsectionMainTitle = this.langService.transform("Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}