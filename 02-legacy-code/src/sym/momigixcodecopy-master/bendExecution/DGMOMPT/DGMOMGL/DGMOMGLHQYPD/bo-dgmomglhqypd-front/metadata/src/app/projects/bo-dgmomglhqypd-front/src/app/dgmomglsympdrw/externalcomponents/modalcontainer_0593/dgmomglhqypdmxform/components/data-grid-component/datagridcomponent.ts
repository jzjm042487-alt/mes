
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

import { Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodel } from '../../viewmodels/datagridcomponentviewmodel';
import { Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBERepository } from '../../models/dgmomglhqypdmxberepository';
import { Modalcontainer0593dgmomglhqypdmxformLangService } from '../../lang/lang-pipe';

import { Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { Modalcontainer0593dgmomglhqypdmxformChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { Modalcontainer0593dgmomglhqypdmxformmomInventoryNumberFieldValueChangedHandler } from '../../viewmodels/handlers/mominventorynumberfieldvaluechangedhandler';
import { Modalcontainer0593dgmomglhqypdmxformdatagridcomponentviewmodelmomInventoryNumberFieldValueChanged1Handler } from '../../viewmodels/handlers/datagridcomponentviewmodelmominventorynumberfieldvaluechanged1handler';
import { DGMOMGLHQYPDMXFormFrmControllerService as DGMOMGLHQYPDMXFormFrmControllerService1 } from '../../services/dgmomglhqypdmxform_frm_controller';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0593dgmomglhqypdmxformDGMOMGLHQYPDMXBERepository },
        Modalcontainer0593dgmomglhqypdmxformLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodelUIState },
        DGMOMGLHQYPDMXFormFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformChangePage1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformmomInventoryNumberFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0593dgmomglhqypdmxformdatagridcomponentviewmodelmomInventoryNumberFieldValueChanged1Handler, multi: true },
]
})
export class Modalcontainer0593dgmomglhqypdmxformDataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];

    @HostBinding('class')
    cls = 'f-struct-wrapper f-utils-fill-flex-column ';
    public viewModel: Modalcontainer0593dgmomglhqypdmxformDataGridComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0593dgmomglhqypdmxformLangService,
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_owil", this.lang, "库区名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomReservoirAreaId_MomReservoirAreaName_1e55e0de_joss","title":"库区名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_q2zu", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomGoodsAllocation_MomGoodsAllocation_20f7a7e9_l6sr","title":"货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_c88s", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialCode_39e48aed_0wbx","title":"物料编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_fqyd", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_bba1877f_b4t3","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomInspectionCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_8hxq", this.lang, "检验编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomInspectionCode_e1261af7_1r8g","title":"检验编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomPeriodValidity',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_m3xh", this.lang, "有效期"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomPeriodValidity_8dc737e3_zuik","title":"有效期","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","format":"yyyy-MM-dd","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_omor", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomSpecifications_9dcdecf1_607y","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf',
                    field: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMark',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_aykf", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMark_6ddc6afd_nmzs","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momPhysicalInventory_94fff282_1b8m',
                    field: 'momPhysicalInventory',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momPhysicalInventory_94fff282_1b8m", this.lang, "实物库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momPhysicalInventory_94fff282_syzg","title":"实物库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momInventoryNumber_cf342783_c4yc',
                    field: 'momInventoryNumber',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momInventoryNumber_cf342783_c4yc", this.lang, "盘点数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momInventoryNumber_cf342783_8lmw","title":"盘点数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'profitLossFigures_27d6bb9f_5lva',
                    field: 'profitLossFigures',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_profitLossFigures_27d6bb9f_5lva", this.lang, "盈亏数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"profitLossFigures_27d6bb9f_cfux","title":"盈亏数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momCreateEdit_LastChangedBy_37b2c35d_gnad',
                    field: 'momCreateEdit_LastChangedBy',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedBy_37b2c35d_gnad", this.lang, "盘点人"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momCreateEdit_LastChangedBy_37b2c35d_1kqy","title":"盘点人","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":256}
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
                    id: 'momCreateEdit_LastChangedOn_8fdf93cc_wbes',
                    field: 'momCreateEdit_LastChangedOn',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_momCreateEdit_LastChangedOn_8fdf93cc_wbes", this.lang, "盘点时间"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momCreateEdit_LastChangedOn_8fdf93cc_8bwn","title":"盘点时间","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","format":"yyyy-MM-dd","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1}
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
    SectiondatagridsectionMainTitle = this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_Section/data-grid-section/mainTitle", this.lang, "");
    SectiondatagridsectionSubTitle = this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_Section/data-grid-section/subTitle", this.lang, "");
    dataGridlineNumberTitle = this.langService.transform("modalcontainer_0593_dgmomglhqypdmxform_DataGrid/dataGrid/lineNumberTitle", this.lang, "");
}