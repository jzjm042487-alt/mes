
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

import { Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodel } from '../../viewmodels/datagridcomponentviewmodel';
import { Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZRepository } from '../../models/dgmomglhqykcyjpzrepository';
import { Modalcontainer2048dgmomglhqyckyjpzcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { Modalcontainer2048dgmomglhqyckyjpzcardChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { Modalcontainer2048dgmomglhqyckyjpzcardmomInventoryUpperLimitFieldValueChangedHandler } from '../../viewmodels/handlers/mominventoryupperlimitfieldvaluechangedhandler';
import { DGMOMGLHQYCKYJPZCardFrmControllerService as DGMOMGLHQYCKYJPZCardFrmControllerService1 } from '../../services/dgmomglhqyckyjpzcard_frm_controller';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYCKYJPZCard-5174-component_dgmomglhqyckyjpzcard_data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2048dgmomglhqyckyjpzcardDGMOMGLHQYKCYJPZRepository },
        Modalcontainer2048dgmomglhqyckyjpzcardLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYCKYJPZCard-5174-component_dgmomglhqyckyjpzcard' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodelUIState },
        DGMOMGLHQYCKYJPZCardFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2048dgmomglhqyckyjpzcardmomInventoryUpperLimitFieldValueChangedHandler, multi: true },
]
})
export class Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: Modalcontainer2048dgmomglhqyckyjpzcardDataGridComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2048dgmomglhqyckyjpzcardLangService,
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
                    id: 'momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8',
                    field: 'momWareHouseId.momWareHouseId_MomWarehouseName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8", this.lang, "仓库名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'DGMOMGLHQYKCYJPZ.momWareHouseId_MomWareHouseId_MomWarehouseName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momWarehouseName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momWareHouseId.momWareHouseId','momWarehouseName':'momWareHouseId.momWareHouseId_MomWarehouseName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_GridField/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_jaa8/editor/LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2e7cad8c_vp7k/dialogTitle", this.lang, "仓库名称"),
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq',
                    field: 'momMaterialId.momMaterialId_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_7crq", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMaterialCode_63cb186d_nnd4","title":"物料编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl',
                    field: 'momMaterialId.momMaterialId_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMaterialName_81edd53d_mczl", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMaterialName_81edd53d_027n","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7',
                    field: 'momMaterialId.momMaterialId_MomMark',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomMark_d9c8240c_82e7", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMark_d9c8240c_0htd","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm',
                    field: 'momMaterialId.momMaterialId_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momMaterialId_MomMaterialId_MomSpecifications_0b960e32_ndtm", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomSpecifications_0b960e32_dwfl","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryUpperLimit_a4156454_4iss',
                    field: 'momInventoryUpperLimit',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryUpperLimit_a4156454_4iss", this.lang, "库存上限"),
                    dataType: 'NumericBox',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momInventoryUpperLimit_a4156454_wf4d","title":"库存上限","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":null,"step":1,"min":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momInventoryLowerLimit_e3313f8e_wc98',
                    field: 'momInventoryLowerLimit',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momInventoryLowerLimit_e3313f8e_wc98", this.lang, "库存下限"),
                    dataType: 'NumericBox',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momInventoryLowerLimit_e3313f8e_97ql","title":"库存下限","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":null,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momConfigurationState_0d819bdc_jf9v',
                    field: 'momConfigurationState',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_momConfigurationState_0d819bdc_jf9v", this.lang, "配置状态"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momConfigurationState_0d819bdc_hl32","title":"配置状态","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_GridField/momConfigurationState_0d819bdc_jf9v/enumData/0", this.lang, "未配置")},{"value": "1","name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_GridField/momConfigurationState_0d819bdc_jf9v/enumData/1", this.lang, "已配置")}],"autoWidth":true}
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
                                    "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_GridField/momConfigurationState_0d819bdc_jf9v/enumData/0", this.lang, "未配置")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_GridField/momConfigurationState_0d819bdc_jf9v/enumData/1", this.lang, "已配置")
                                }]
                        }
                    }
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
    SectiondatagridsectionMainTitle = this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("modalcontainer_2048_dgmomglhqyckyjpzcard_DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}