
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
import { DGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { LangService } from '../../lang/lang-pipe';

import { DataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { DataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';
import { datagridcomponentviewmodelopenDialog1Handler } from '../../viewmodels/handlers/datagridcomponentviewmodelopendialog1handler';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMLJCRKSYMRepository },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: datagridcomponentviewmodelopenDialog1Handler, multi: true },
        ]
})
export class DataGridComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGridDataGrid')
    dataGridDataGrid: DatagridComponent;
    dataGridColumns =[];
    @ViewChild('dataGridmanageTemplate') dataGridmanageTemplate: TemplateRef<any>;
    dataGridmomDocumentStateCellStyle = (value, rowData, rowIndex) => {
    if (value == '2') {
        return {
            style: {
                color: 'red',
                fontWeight: 800
            }
        };
    } else if (value == '0') {
       return {
            style: {
                color: '#67c23a',
                fontWeight: 800
            }
        }; 
    }else {
        return {
            style: {
                color: '#2d2f33',
                fontWeight: 800
            }
        };
    }
}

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
                    id: 'momCode_79bcc219_v8j3',
                    field: 'momCode',
                    width: 150,
                    title: this.langService.transform("momCode_79bcc219_v8j3", this.lang, "单据编号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momProductionPlan_MomProductionPlan_momJobNumber_75c3e28e_w4vc',
                    field: 'momProductionPlan.momProductionPlan_momJobNumber',
                    width: 150,
                    title: this.langService.transform("momProductionPlan_MomProductionPlan_momJobNumber_75c3e28e_w4vc", this.lang, "工号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momProductionPlan_MomProductionPlan_momPartsDrawingNumber_8502c2fb_o2vd',
                    field: 'momProductionPlan.momProductionPlan_momPartsDrawingNumber',
                    width: 150,
                    title: this.langService.transform("momProductionPlan_MomProductionPlan_momPartsDrawingNumber_8502c2fb_o2vd", this.lang, "部件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momPartDrawingNumber_02eb92fd_1v5q',
                    field: 'momPartDrawingNumber',
                    width: 150,
                    title: this.langService.transform("momPartDrawingNumber_02eb92fd_1v5q", this.lang, "零件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momPartName_669128cb_a76x',
                    field: 'momPartName',
                    width: 150,
                    title: this.langService.transform("momPartName_669128cb_a76x", this.lang, "零件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momMaterialQuality_a80066fc_6atn',
                    field: 'momMaterialQuality',
                    width: 150,
                    title: this.langService.transform("momMaterialQuality_a80066fc_6atn", this.lang, "材质"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momSpecifications_87125d34_sim2',
                    field: 'momSpecifications',
                    width: 150,
                    title: this.langService.transform("momSpecifications_87125d34_sim2", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momNumber_6dfd5e5b_ntcd',
                    field: 'momNumber',
                    width: 150,
                    title: this.langService.transform("momNumber_6dfd5e5b_ntcd", this.lang, "入库数量"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momlnOrOutBoundTime_a39a15ee_aht6',
                    field: 'momlnOrOutBoundTime',
                    width: 150,
                    title: this.langService.transform("momlnOrOutBoundTime_a39a15ee_aht6", this.lang, "入库时间"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momManufacturers_4831c705_3gbr',
                    field: 'momManufacturers',
                    width: 150,
                    title: this.langService.transform("momManufacturers_4831c705_3gbr", this.lang, "厂商"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momReservoirArea_a98d49f5_enkx',
                    field: 'momReservoirArea',
                    width: 150,
                    title: this.langService.transform("momReservoirArea_a98d49f5_enkx", this.lang, "入库库区"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momGoodsAllocation_0fc66b09_v2bw',
                    field: 'momGoodsAllocation',
                    width: 150,
                    title: this.langService.transform("momGoodsAllocation_0fc66b09_v2bw", this.lang, "入库货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momWarehouseId_MomWarehouseId_MomWarehouseName_20dfc0d5_2tts',
                    field: 'momWarehouseId.momWarehouseId_MomWarehouseName',
                    width: 150,
                    title: this.langService.transform("momWarehouseId_MomWarehouseId_MomWarehouseName_20dfc0d5_2tts", this.lang, "仓库名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momPartNumber_fc31ee26_icri',
                    field: 'momPartNumber',
                    width: 150,
                    title: this.langService.transform("momPartNumber_fc31ee26_icri", this.lang, "零件编号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momProductionPlan_MomProductionPlan_momPartsDrawingName_ed26be23_bxgk',
                    field: 'momProductionPlan.momProductionPlan_momPartsDrawingName',
                    width: 150,
                    title: this.langService.transform("momProductionPlan_MomProductionPlan_momPartsDrawingName_ed26be23_bxgk", this.lang, "部件名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momHandledBy_MomHandledBy_Name_6a7b7350_6tn6',
                    field: 'momHandledBy.momHandledBy_Name',
                    width: 120,
                    title: this.langService.transform("momHandledBy_MomHandledBy_Name_6a7b7350_6tn6", this.lang, "经手人"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    id: 'momDocumentState_590ecb0d_l0kx',
                    field: 'momDocumentState',
                    width: 150,
                    title: this.langService.transform("momDocumentState_590ecb0d_l0kx", this.lang, "单据状态"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    styler: this.dataGridmomDocumentStateCellStyle,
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
                    showTips: true,
                    tipMode: "auto",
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
                                    "name": this.langService.transform("GridField/momDocumentState_590ecb0d_l0kx/enumData/0", this.lang, "已完成")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momDocumentState_590ecb0d_l0kx/enumData/1", this.lang, "存草稿")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momDocumentState_590ecb0d_l0kx/enumData/2", this.lang, "已红冲")
                                },
                                {
                                    "value": "3",
                                    "name": this.langService.transform("GridField/momDocumentState_590ecb0d_l0kx/enumData/3", this.lang, "待出库")
                                },
                                {
                                    "value": "4",
                                    "name": this.langService.transform("GridField/momDocumentState_590ecb0d_l0kx/enumData/4", this.lang, "待入库")
                                }]
                        }
                    }
                },
                {
                    id: 'momWeight_169b5826_ar5s',
                    field: 'momWeight',
                    width: 150,
                    title: this.langService.transform("momWeight_169b5826_ar5s", this.lang, "重量/kg"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momBoxNo_ea690857_2vyb',
                    field: 'momBoxNo',
                    width: 150,
                    title: this.langService.transform("momBoxNo_ea690857_2vyb", this.lang, "箱号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momProcessRoute_9b3388f5_ko6h',
                    field: 'momProcessRoute',
                    width: 150,
                    title: this.langService.transform("momProcessRoute_9b3388f5_ko6h", this.lang, "工艺路线"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momNotes_9d5017e4_auba',
                    field: 'momNotes',
                    width: 150,
                    title: this.langService.transform("momNotes_9d5017e4_auba", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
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
                    showTips: true,
                    tipMode: "auto",
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'dataGrid_caozuolie',
                    width: 200,
                    title: this.langService.transform("DataGrid/dataGrid/OperateColumn", this.lang, "操作"),
                    dataType: 'string',
                    template: this.dataGridmanageTemplate,
                    align: 'center',
                    halign: 'center',
                    isMultilingualField: false,
                    fixed: 'right',
                    visible: () => { return true;},
                    filter: false,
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