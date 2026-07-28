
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

import { Modalcontainer2735qthcviewLjslcrkmxComponentViewmodel } from '../../viewmodels/ljslcrkmxcomponentviewmodel';
import { Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { Modalcontainer2735qthcviewLangService } from '../../lang/lang-pipe';

import { Modalcontainer2735qthcviewLjslcrkmxComponentViewmodelForm } from '../../viewmodels/form/ljslcrkmxcomponentviewmodelform';
import { Modalcontainer2735qthcviewLjslcrkmxComponentViewmodelUIState } from '../../viewmodels/uistate/ljslcrkmxcomponentviewmodeluistate';
import { Modalcontainer2735qthcviewljslcrkmxAddItem1Handler } from '../../viewmodels/handlers/ljslcrkmxadditem1handler';
import { Modalcontainer2735qthcviewljslcrkmxRemoveItem1Handler } from '../../viewmodels/handlers/ljslcrkmxremoveitem1handler';

@Component({
    selector: 'app-ljslcrkmxcomponent',
    templateUrl: './ljslcrkmxcomponent.html',
    styleUrls: ['./ljslcrkmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'QTHCVIEW-tfjy-component_qthcview_ljslcrkmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2735qthcviewDGMOMGLLJJCKGLSLCRKRepository },
        Modalcontainer2735qthcviewLangService,
        { provide: NAMESPACE, useValue: 'QTHCVIEW-tfjy-component_qthcview' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer2735qthcviewLjslcrkmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2735qthcviewLjslcrkmxComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer2735qthcviewLjslcrkmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2735qthcviewljslcrkmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2735qthcviewljslcrkmxRemoveItem1Handler, multi: true },
        ]
})
export class Modalcontainer2735qthcviewLjslcrkmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_ljslcrkmxDataGrid')
    dataGrid_ljslcrkmxDataGrid: DatagridComponent;
    dataGrid_ljslcrkmxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer2735qthcviewLjslcrkmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2735qthcviewLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_ljslcrkmxDataGrid);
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
        this.dataGrid_ljslcrkmxColumns =[
            [
                {
                    id: 'momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3',
                    field: 'momMaterialId.momMaterialId_MomMaterialCode',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_9pj3", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMaterialCode_152b1a9a_hkb1","title":"物料编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4',
                    field: 'momMaterialId.momMaterialId_MomMaterialName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_tqq4", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMaterialName_89bb91f7_3n90","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8',
                    field: 'momMaterialId.momMaterialId_MomMark',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momMaterialId_MomMaterialId_MomMark_f50cd9aa_2iq8", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMark_f50cd9aa_okrm","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw',
                    field: 'momMaterialId.momMaterialId_MomSpecifications',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_6lyw", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomSpecifications_bbeb63cf_3j1x","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomUnit_f7893555_ayew',
                    field: 'momMaterialId.momMaterialId_MomUnit',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momMaterialId_MomMaterialId_MomUnit_f7893555_ayew", this.lang, "单位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomUnit_f7893555_2tfd","title":"单位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momIsSpecialUse_e3985f38_abdf',
                    field: 'momIsSpecialUse',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momIsSpecialUse_e3985f38_abdf", this.lang, "是否专用"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momIsSpecialUse_e3985f38_vem7","title":"是否专用","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("modalcontainer_2735_qthcview_GridField/momIsSpecialUse_e3985f38_abdf/enumData/0", this.lang, "否")},{"value": "1","name": this.langService.transform("modalcontainer_2735_qthcview_GridField/momIsSpecialUse_e3985f38_abdf/enumData/1", this.lang, "是")}],"autoWidth":true,"showDisabledItem":true}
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
                                    "name": this.langService.transform("modalcontainer_2735_qthcview_GridField/momIsSpecialUse_e3985f38_abdf/enumData/0", this.lang, "否")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("modalcontainer_2735_qthcview_GridField/momIsSpecialUse_e3985f38_abdf/enumData/1", this.lang, "是")
                                }]
                        }
                    }
                },
                {
                    id: 'momQuantity_6900b555_5h0y',
                    field: 'momQuantity',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momQuantity_6900b555_5h0y", this.lang, "出入库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momQuantity_6900b555_lewo","title":"出入库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_181j", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_6da41a5a_dl69","title":"货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_7313", this.lang, "库区名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirArea_MomReservoirArea_MomReservoirAreaName_389652a3_hfo1","title":"库区名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInspectionCode_7f8eefd1_902g',
                    field: 'momInspectionCode',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momInspectionCode_7f8eefd1_902g", this.lang, "检验编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInspectionCode_7f8eefd1_m9yp","title":"检验编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPeriodValidity_bb2f8aa1_qxe7',
                    field: 'momPeriodValidity',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momPeriodValidity_bb2f8aa1_qxe7", this.lang, "有效期"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momPeriodValidity_bb2f8aa1_vei6","title":"有效期","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1,"firstDayOfWeek":"mo"}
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
                    id: 'momBakingCount_c19fcca5_el2z',
                    field: 'momBakingCount',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2735_qthcview_momBakingCount_c19fcca5_el2z", this.lang, "烘焙次数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momBakingCount_c19fcca5_8zru","title":"烘焙次数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    formatter: {"type":"number","options":{"precision":0,"thousand":",","decimal":"."}}
                }
            ]
        ]; 
        this.viewModel.dataGrid_ljslcrkmxColumns= this.dataGrid_ljslcrkmxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_ljslcrkmxColumns";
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
    dataGrid_ljslcrkmxRowStyle= (rowData) => {
    if ((rowData.momRedRush == '2')) {
        return {
            style: {
                "font-size":"20px",
                color: '#d13d48',
                background: '#fff'
            }
        }
    }
    else if (rowData.momRedRush=='1') {
        return {
            style: {
                "font-size":"20px",                
                color: '#07bad6',
                background: '#fff'
            }
        }
    } else {
        return {
            style: {
                "font-size":"20px",                
                color: '#1e1e1e',
                background: '#fff'
            }
        }
    }
}
    dataGrid_ljslcrkmxlineNumberTitle = this.langService.transform("modalcontainer_2735_qthcview_DataGrid/dataGrid_ljslcrkmx/lineNumberTitle", this.lang, "");
}