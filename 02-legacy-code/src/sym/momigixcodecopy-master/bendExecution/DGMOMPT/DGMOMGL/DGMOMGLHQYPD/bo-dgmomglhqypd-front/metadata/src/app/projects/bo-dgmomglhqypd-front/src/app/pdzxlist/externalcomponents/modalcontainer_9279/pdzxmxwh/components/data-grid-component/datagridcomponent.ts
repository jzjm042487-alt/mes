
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

import { Modalcontainer9279pdzxmxwhDataGridComponentViewmodel } from '../../viewmodels/datagridcomponentviewmodel';
import { Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBERepository } from '../../models/dgmomglhqypdmxberepository';
import { Modalcontainer9279pdzxmxwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer9279pdzxmxwhDataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { Modalcontainer9279pdzxmxwhDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { Modalcontainer9279pdzxmxwhChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { Modalcontainer9279pdzxmxwhmomInventoryNumberFieldValueChangedHandler } from '../../viewmodels/handlers/mominventorynumberfieldvaluechangedhandler';
import { PDZXMXWHFrmControllerService as PDZXMXWHFrmControllerService1 } from '../../services/pdzxmxwh_frm_controller';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PDZXMXWH-xae4-component_pdzxmxwh_data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer9279pdzxmxwhDGMOMGLHQYPDMXBERepository },
        Modalcontainer9279pdzxmxwhLangService,
        { provide: NAMESPACE, useValue: 'PDZXMXWH-xae4-component_pdzxmxwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer9279pdzxmxwhDataGridComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer9279pdzxmxwhDataGridComponentViewmodelUIState },
        PDZXMXWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer9279pdzxmxwhDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9279pdzxmxwhmomInventoryNumberFieldValueChangedHandler, multi: true },
]
})
export class Modalcontainer9279pdzxmxwhDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: Modalcontainer9279pdzxmxwhDataGridComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer9279pdzxmxwhLangService,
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_88vp", this.lang, "检验编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_891ec1dd_7dmt","title":"检验编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_qxtj", this.lang, "有效期"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_d3949be2_ioxl","title":"有效期","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1}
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
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_gibt", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_187902f9_608d","title":"货位","placeHolder":"","readonly":true,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_guia", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_e6469b58_b7rc","title":"物料编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_2g1k", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_d8f900f9_brf0","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_epvf", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_d63a843a_doew","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_2yo9", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_bcbe0610_l0hf","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momPhysicalInventory_ee706132_e5gh',
                    field: 'momPhysicalInventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momPhysicalInventory_ee706132_e5gh", this.lang, "实物库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momPhysicalInventory_ee706132_bgmq","title":"实物库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momInventoryNumber_b69367f3_pngc',
                    field: 'momInventoryNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryNumber_b69367f3_pngc", this.lang, "盘点数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momInventoryNumber_b69367f3_q347","title":"盘点数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":false,"bigNumber":false,"showButton":true,"showZero":false}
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
                    id: 'profitLossFigures_3a1dbb30_ubp9',
                    field: 'profitLossFigures',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_profitLossFigures_3a1dbb30_ubp9", this.lang, "盈亏数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"profitLossFigures_3a1dbb30_h6p6","title":"盈亏数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":false,"bigNumber":false,"showButton":true,"showZero":false}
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momInventoryTime_3a789b03_sfna',
                    field: 'momInventoryTime',
                    width: 120,
                    title: this.langService.transform("modalcontainer_9279_pdzxmxwh_momInventoryTime_3a789b03_sfna", this.lang, "盘点时间"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momInventoryTime_3a789b03_hnyf","title":"盘点时间","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","format":"yyyy-MM-dd","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1}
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
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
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
    SectiondatagridsectionMainTitle = this.langService.transform("modalcontainer_9279_pdzxmxwh_Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("modalcontainer_9279_pdzxmxwh_Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("modalcontainer_9279_pdzxmxwh_DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}