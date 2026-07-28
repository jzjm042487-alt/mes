
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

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
import { DGMOMGLSYMRCLGXTQQRepository } from '../../models/dgmomglsymrclgxtqqrepository';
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
        { provide: Repository, useExisting: DGMOMGLSYMRCLGXTQQRepository },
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
                    id: 'momMaterialnew_b66ade8c_9fjn',
                    field: 'momMaterialnew',
                    width: 120,
                    title: this.langService.transform("momMaterialnew_b66ade8c_9fjn", this.lang, "材质"),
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
                            "uri": 'DGMOMGLSYMRCLGXTQQ.momMaterialnew',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialQuality',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'momMaterialQuality':'momMaterialnew'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":false,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("GridField/momMaterialnew_b66ade8c_9fjn/editor/LookupEdit/momMaterialnew_b66ade8c_j8ih/dialogTitle", this.lang, "材质"),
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
                    id: 'momLowerLimitWallThickness_5ac25624_fht4',
                    field: 'momLowerLimitWallThickness',
                    width: 120,
                    title: this.langService.transform("momLowerLimitWallThickness_5ac25624_fht4", this.lang, "壁厚下限值"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momLowerLimitWallThickness_5ac25624_19x1","title":"壁厚下限值","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momLowerLimitOperator_93c6b9f7_5v6v',
                    field: 'momLowerLimitOperator',
                    width: 120,
                    title: this.langService.transform("momLowerLimitOperator_93c6b9f7_5v6v", this.lang, "壁厚下限值比较符"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momLowerLimitOperator_93c6b9f7_2omv","title":"壁厚下限值比较符","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("GridField/momLowerLimitOperator_93c6b9f7_5v6v/enumData/0", this.lang, ">")},{"value": "1","name": this.langService.transform("GridField/momLowerLimitOperator_93c6b9f7_5v6v/enumData/1", this.lang, "≥")}],"autoWidth":true}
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
                                    "name": this.langService.transform("GridField/momLowerLimitOperator_93c6b9f7_5v6v/enumData/0", this.lang, ">")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momLowerLimitOperator_93c6b9f7_5v6v/enumData/1", this.lang, "≥")
                                }]
                        }
                    }
                },
                {
                    id: 'momUpperLimitWallThickness_450eadd7_jjo5',
                    field: 'momUpperLimitWallThickness',
                    width: 120,
                    title: this.langService.transform("momUpperLimitWallThickness_450eadd7_jjo5", this.lang, "壁厚上限值"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momUpperLimitWallThickness_450eadd7_l2lt","title":"壁厚上限值","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momUpperLimitOperator_72a1bfb7_ka5o',
                    field: 'momUpperLimitOperator',
                    width: 120,
                    title: this.langService.transform("momUpperLimitOperator_72a1bfb7_ka5o", this.lang, "壁厚上限值比较符"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momUpperLimitOperator_72a1bfb7_fljx","title":"壁厚上限值比较符","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("GridField/momUpperLimitOperator_72a1bfb7_ka5o/enumData/0", this.lang, "<")},{"value": "1","name": this.langService.transform("GridField/momUpperLimitOperator_72a1bfb7_ka5o/enumData/1", this.lang, "≤")}],"autoWidth":true}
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
                                    "name": this.langService.transform("GridField/momUpperLimitOperator_72a1bfb7_ka5o/enumData/0", this.lang, "<")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momUpperLimitOperator_72a1bfb7_ka5o/enumData/1", this.lang, "≤")
                                }]
                        }
                    }
                },
                {
                    id: 'momLeadTime_3dfc0d1a_v9j9',
                    field: 'momLeadTime',
                    width: 120,
                    title: this.langService.transform("momLeadTime_3dfc0d1a_v9j9", this.lang, "提前期(h)"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    enableBatchEdit:true,
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momLeadTime_3dfc0d1a_t6a8","title":"提前期(h)","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                }
            ]
        ]; 
        this.viewModel.dataGridColumns= this.dataGridColumns;
        this.viewModel.dataGridColumnsName= "dataGridColumns";
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectiondatagridsectionMainTitle = this.langService.transform("Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}