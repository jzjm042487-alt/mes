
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
import { DGMOMGLHQYHBJLKRepository } from '../../models/dgmomglhqyhbjlkrepository';
import { LangService } from '../../lang/lang-pipe';

import { DataGridComponentViewmodelForm } from '../../viewmodels/form/datagridcomponentviewmodelform';
import { DataGridComponentViewmodelUIState } from '../../viewmodels/uistate/datagridcomponentviewmodeluistate';
import { ChangePage1Handler } from '../../viewmodels/handlers/changepage1handler';

@Component({
    selector: 'app-datagridcomponent',
    templateUrl: './datagridcomponent.html',
    styleUrls: ['./datagridcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'data-grid-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHBJLKRepository },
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
                    id: 'id_dc2ec69a_55sw',
                    field: 'id',
                    width: 120,
                    title: this.langService.transform("id_dc2ec69a_55sw", this.lang, "主键"),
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
                    id: 'version_66949638_iajm',
                    field: 'version',
                    width: 120,
                    title: this.langService.transform("version_66949638_iajm", this.lang, "版本"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momHJGLId_1a02c1b9_zruz',
                    field: 'momHJGLId.momHJGLId',
                    width: 120,
                    title: this.langService.transform("momHJGLId_1a02c1b9_zruz", this.lang, "烘机管理id"),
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
                    id: 'momHJGLId_MomHJGLId_ID_eb4788b8_23ce',
                    field: 'momHJGLId.momHJGLId_ID',
                    width: 120,
                    title: this.langService.transform("momHJGLId_MomHJGLId_ID_eb4788b8_23ce", this.lang, "主键"),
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
                    id: 'momHJGLId_MomHJGLId_MomDryingMachineNumber_3ef0ba06_ox79',
                    field: 'momHJGLId.momHJGLId_MomDryingMachineNumber',
                    width: 120,
                    title: this.langService.transform("momHJGLId_MomHJGLId_MomDryingMachineNumber_3ef0ba06_ox79", this.lang, "烘机编号"),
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
                    id: 'momHJGLId_MomHJGLId_MomDryingMachineName_2541255c_lvcb',
                    field: 'momHJGLId.momHJGLId_MomDryingMachineName',
                    width: 120,
                    title: this.langService.transform("momHJGLId_MomHJGLId_MomDryingMachineName_2541255c_lvcb", this.lang, "烘机名称"),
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
                    id: 'momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44',
                    field: 'momHJGLId.momHJGLId_MomDryingMachineType',
                    width: 120,
                    title: this.langService.transform("momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44", this.lang, "烘机类型"),
                    dataType: 'enum',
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
                                    "name": this.langService.transform("GridField/momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44/enumData/0", this.lang, "常规")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momHJGLId_MomHJGLId_MomDryingMachineType_b81adc8b_2p44/enumData/1", this.lang, "核电")
                                }]
                        }
                    }
                },
                {
                    id: 'momInventoryId_794967ec_wtlf',
                    field: 'momInventoryId.momInventoryId',
                    width: 120,
                    title: this.langService.transform("momInventoryId_794967ec_wtlf", this.lang, "库存明细id"),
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
                    id: 'momInventoryId_MomInventoryId_ID_22f10d7e_spst',
                    field: 'momInventoryId.momInventoryId_ID',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_ID_22f10d7e_spst", this.lang, "主键"),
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
                    id: 'momInventoryId_MomInventoryId_MomPhysicallnventory_98d18c53_hsoz',
                    field: 'momInventoryId.momInventoryId_MomPhysicallnventory',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomPhysicallnventory_98d18c53_hsoz", this.lang, "实物库存"),
                    dataType: 'number',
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momInventoryId_MomInventoryId_MomMaterialId_44c39542_c4vm',
                    field: 'momInventoryId.momInventoryId_MomMaterialId',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomMaterialId_44c39542_c4vm", this.lang, "物料信息id"),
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
                    id: 'momInventoryId_MomInventoryId_MomGoodsAllocationId_94bc3cf6_wsa5',
                    field: 'momInventoryId.momInventoryId_MomGoodsAllocationId',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomGoodsAllocationId_94bc3cf6_wsa5", this.lang, "货位id"),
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
                    id: 'momInventoryId_MomInventoryId_MomInspectionCode_329bbddf_9nna',
                    field: 'momInventoryId.momInventoryId_MomInspectionCode',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomInspectionCode_329bbddf_9nna", this.lang, "检验编码"),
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
                    id: 'momInventoryId_MomInventoryId_MomPeriodValidity_b994176d_b33k',
                    field: 'momInventoryId.momInventoryId_MomPeriodValidity',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomPeriodValidity_b994176d_b33k", this.lang, "有效期"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_ccbf7673_0xcf',
                    field: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_ccbf7673_0xcf", this.lang, "物料编码"),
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
                    id: 'momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_148686ce_5gnh',
                    field: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_148686ce_5gnh", this.lang, "物料名称"),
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
                    id: 'momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_fa2ae8b1_j1li',
                    field: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_fa2ae8b1_j1li", this.lang, "牌号"),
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
                    id: 'momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_60ed8635_ir7f',
                    field: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_60ed8635_ir7f", this.lang, "规格"),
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
                    id: 'momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_4a5f1b93_683l',
                    field: 'momInventoryId.momInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_4a5f1b93_683l", this.lang, "单位"),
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
                    id: 'momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_a951d5ff_uv1r',
                    field: 'momInventoryId.momInventoryId_MomGoodsAllocation_MomGoodsAllocation',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_a951d5ff_uv1r", this.lang, "货位"),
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
                    id: 'momInventoryId_MomInventoryId_MomStartBakingTime_18e44939_yv81',
                    field: 'momInventoryId.momInventoryId_MomStartBakingTime',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomStartBakingTime_18e44939_yv81", this.lang, "开始烘焙时间"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momInventoryId_MomInventoryId_MomEndBakingTime_3bb82c5f_tnjk',
                    field: 'momInventoryId.momInventoryId_MomEndBakingTime',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomEndBakingTime_3bb82c5f_tnjk", this.lang, "完成烘焙时间"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momInventoryId_MomInventoryId_MomActualMinTemp_02389d4e_ak0h',
                    field: 'momInventoryId.momInventoryId_MomActualMinTemp',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomActualMinTemp_02389d4e_ak0h", this.lang, "实际最低温度"),
                    dataType: 'number',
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momInventoryId_MomInventoryId_MomActualMaxTemp_0bd4ba71_h2ux',
                    field: 'momInventoryId.momInventoryId_MomActualMaxTemp',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomActualMaxTemp_0bd4ba71_h2ux", this.lang, "实际最高温度"),
                    dataType: 'number',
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momInventoryId_MomInventoryId_MomReachTempTime_5be90a23_kpdm',
                    field: 'momInventoryId.momInventoryId_MomReachTempTime',
                    width: 120,
                    title: this.langService.transform("momInventoryId_MomInventoryId_MomReachTempTime_5be90a23_kpdm", this.lang, "达到温度时间"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momEmployeeId_6f2af5fd_jkld',
                    field: 'momEmployeeId.momEmployeeId',
                    width: 120,
                    title: this.langService.transform("momEmployeeId_6f2af5fd_jkld", this.lang, "操作人"),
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
                    id: 'momEmployeeId_MomEmployeeId_ID_1e847470_bwac',
                    field: 'momEmployeeId.momEmployeeId_ID',
                    width: 120,
                    title: this.langService.transform("momEmployeeId_MomEmployeeId_ID_1e847470_bwac", this.lang, "ID"),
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
                    id: 'momEmployeeId_MomEmployeeId_Code_9ee3d91d_fva3',
                    field: 'momEmployeeId.momEmployeeId_Code',
                    width: 120,
                    title: this.langService.transform("momEmployeeId_MomEmployeeId_Code_9ee3d91d_fva3", this.lang, "编号"),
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
                    id: 'momEmployeeId_MomEmployeeId_Name_5b829ce0_qfia',
                    field: 'momEmployeeId.momEmployeeId_Name',
                    width: 120,
                    title: this.langService.transform("momEmployeeId_MomEmployeeId_Name_5b829ce0_qfia", this.lang, "名称"),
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
                    id: 'momCreateEdit_9b7d73e4_2xcs',
                    field: 'momCreateEdit',
                    width: 120,
                    title: this.langService.transform("momCreateEdit_9b7d73e4_2xcs", this.lang, "数据新增和更新的人和时间"),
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
                    id: 'momDataState_05b9b511_s22g',
                    field: 'momDataState',
                    width: 120,
                    title: this.langService.transform("momDataState_05b9b511_s22g", this.lang, "数据状态(0:有效，1:无效)"),
                    dataType: 'boolean',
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
                    formatter: 
                    {
                        "type": "boolean",
                        "options":
                        {
            
                            "trueText": this.langService.transform("GridField/momDataState_05b9b511_s22g/formatter/trueText", this.lang, "是"),
                            "falseText": this.langService.transform("GridField/momDataState_05b9b511_s22g/formatter/falseText", this.lang, "否"),
                    }
                }
                },
                {
                    id: 'momMigrationTaskId_6b44afb3_h4zh',
                    field: 'momMigrationTaskId.momMigrationTaskId',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_6b44afb3_h4zh", this.lang, "移库任务主表Id"),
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
                    id: 'momMigrationTaskId_MomMigrationTaskId_ID_acfe5874_j5gb',
                    field: 'momMigrationTaskId.momMigrationTaskId_ID',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_ID_acfe5874_j5gb", this.lang, "主键"),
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
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomExecutionStatus',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i", this.lang, "执行状态 (0: 未开始 1：执行中 2：已完成）"),
                    dataType: 'enum',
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
                                    "name": this.langService.transform("GridField/momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i/enumData/0", this.lang, "未开始")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i/enumData/1", this.lang, "执行中")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momMigrationTaskId_MomMigrationTaskId_MomExecutionStatus_16c90bce_hd7i/enumData/2", this.lang, "已完成")
                                }]
                        }
                    }
                },
                {
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomTansferTime_e91e6d10_ji5i',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomTansferTime',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomTansferTime_e91e6d10_ji5i", this.lang, "移库时间"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomTaskTime_7a8b77d3_8ofy',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomTaskTime',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomTaskTime_7a8b77d3_8ofy", this.lang, "任务时间"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomEmployeeld_6515b128_6ox2',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomEmployeeld',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomEmployeeld_6515b128_6ox2", this.lang, "申请人"),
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
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomGenerationMethod',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627", this.lang, "生成方式 (0: 手动生成 1：自动生成）"),
                    dataType: 'enum',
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
                                    "name": this.langService.transform("GridField/momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627/enumData/0", this.lang, "手动生成")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momMigrationTaskId_MomMigrationTaskId_MomGenerationMethod_72163443_4627/enumData/1", this.lang, "自动生成")
                                }]
                        }
                    }
                },
                {
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomTaskNumber_bcc0ecb1_la8t',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomTaskNumber',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomTaskNumber_bcc0ecb1_la8t", this.lang, "任务编号"),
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
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomWarehouseId_075d9be0_naoq',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomWarehouseId',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomWarehouseId_075d9be0_naoq", this.lang, "作业仓库"),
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
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomBakingTime_54a57387_hw4r',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomBakingTime',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomBakingTime_54a57387_hw4r", this.lang, "烘焙时间"),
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
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature_46dcfe96_wuvg',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomBakingTemperature',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomBakingTemperature_46dcfe96_wuvg", this.lang, "烘焙温度"),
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
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume_cf9a3475_rwkh',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomSumBakingVolume',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomSumBakingVolume_cf9a3475_rwkh", this.lang, "总烘焙量"),
                    dataType: 'number',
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume_8051bc83_lnad',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomWaitBakingVolume',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomWaitBakingVolume_8051bc83_lnad", this.lang, "待烘焙量"),
                    dataType: 'number',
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momMigrationTaskId_MomMigrationTaskId_MomBakingDetails_8f8d5859_6olo',
                    field: 'momMigrationTaskId.momMigrationTaskId_MomBakingDetails',
                    width: 120,
                    title: this.langService.transform("momMigrationTaskId_MomMigrationTaskId_MomBakingDetails_8f8d5859_6olo", this.lang, "烘焙明细"),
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
                    id: 'momBakingStatus_a66717e1_6khh',
                    field: 'momBakingStatus',
                    width: 120,
                    title: this.langService.transform("momBakingStatus_a66717e1_6khh", this.lang, "烘焙状态（郭老板，烘焙执行app用）"),
                    dataType: 'enum',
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
                                    "name": this.langService.transform("GridField/momBakingStatus_a66717e1_6khh/enumData/0", this.lang, "待烘焙")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momBakingStatus_a66717e1_6khh/enumData/1", this.lang, "烘焙中")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momBakingStatus_a66717e1_6khh/enumData/2", this.lang, "停炉中")
                                },
                                {
                                    "value": "3",
                                    "name": this.langService.transform("GridField/momBakingStatus_a66717e1_6khh/enumData/3", this.lang, "保温中")
                                },
                                {
                                    "value": "4",
                                    "name": this.langService.transform("GridField/momBakingStatus_a66717e1_6khh/enumData/4", this.lang, "已结束")
                                }]
                        }
                    }
                },
                {
                    id: 'momBakingStartTime_f665732b_7pvm',
                    field: 'momBakingStartTime',
                    width: 120,
                    title: this.langService.transform("momBakingStartTime_f665732b_7pvm", this.lang, "烘焙开始时间（郭老板，烘焙执行app用）"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momBakingEndTime_a17aa565_bqtu',
                    field: 'momBakingEndTime',
                    width: 120,
                    title: this.langService.transform("momBakingEndTime_a17aa565_bqtu", this.lang, "烘焙结束时间（郭老板，烘焙执行app用）"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momBWStartTime_5b2f7a2d_zve0',
                    field: 'momBWStartTime',
                    width: 120,
                    title: this.langService.transform("momBWStartTime_5b2f7a2d_zve0", this.lang, "保温开始时间（郭老板，烘焙执行app用）"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momMaxBWTime_7977ac46_golj',
                    field: 'momMaxBWTime',
                    width: 120,
                    title: this.langService.transform("momMaxBWTime_7977ac46_golj", this.lang, "最大保温时间（郭老板，烘焙执行app用）"),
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
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                },
                {
                    id: 'momMaxFurnacesNum_09009124_wq7m',
                    field: 'momMaxFurnacesNum',
                    width: 120,
                    title: this.langService.transform("momMaxFurnacesNum_09009124_wq7m", this.lang, "最大装炉量（郭老板，烘焙执行app用）"),
                    dataType: 'number',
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momActualFurnacesNum_39c43cd9_isu3',
                    field: 'momActualFurnacesNum',
                    width: 120,
                    title: this.langService.transform("momActualFurnacesNum_39c43cd9_isu3", this.lang, "实际装炉量（郭老板，烘焙执行app用）"),
                    dataType: 'number',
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
                    formatter: {"type":"number","options":{"precision":2,"thousand":",","decimal":"."}}
                },
                {
                    id: 'momType_ad7d6a3e_i78x',
                    field: 'momType',
                    width: 120,
                    title: this.langService.transform("momType_ad7d6a3e_i78x", this.lang, "数据区分（列表过滤用-----正常烘焙）"),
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