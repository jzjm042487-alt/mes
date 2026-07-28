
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

import { Modalcontainer2807tqckwhLjslcrkmxComponentViewmodel } from '../../viewmodels/ljslcrkmxcomponentviewmodel';
import { Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKRepository } from '../../models/dgmomglljjckglslcrkrepository';
import { Modalcontainer2807tqckwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer2807tqckwhLjslcrkmxComponentViewmodelForm } from '../../viewmodels/form/ljslcrkmxcomponentviewmodelform';
import { Modalcontainer2807tqckwhLjslcrkmxComponentViewmodelUIState } from '../../viewmodels/uistate/ljslcrkmxcomponentviewmodeluistate';
import { Modalcontainer2807tqckwhljslcrkmxAddItem1Handler } from '../../viewmodels/handlers/ljslcrkmxadditem1handler';
import { Modalcontainer2807tqckwhljslcrkmxRemoveItem1Handler } from '../../viewmodels/handlers/ljslcrkmxremoveitem1handler';
import { Modalcontainer2807tqckwhrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';
import { Modalcontainer2807tqckwhmomIsSpecialUseFieldValueChangedHandler } from '../../viewmodels/handlers/momisspecialusefieldvaluechangedhandler';
import { Modalcontainer2807tqckwhljslcrkmxcomponentviewmodelmomIsSpecialUseFieldValueChanged1Handler } from '../../viewmodels/handlers/ljslcrkmxcomponentviewmodelmomisspecialusefieldvaluechanged1handler';
import { Modalcontainer2807tqckwhmomIsSpecialUseValueChangedHandler } from '../../viewmodels/handlers/momisspecialusevaluechangedhandler';
import { Modalcontainer2807tqckwhmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2Handler } from '../../viewmodels/handlers/mommaterialidmommaterialidmommaterialnamefieldvaluechanging2handler';
import { Modalcontainer2807tqckwhljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21Handler } from '../../viewmodels/handlers/ljslcrkmxcomponentviewmodelmommaterialidmommaterialidmommaterialnamefieldvaluechanging21handler';
import { TQCKWHFrmControllerService as TQCKWHFrmControllerService1 } from '../../services/tqckwh_frm_controller';

@Component({
    selector: 'app-ljslcrkmxcomponent',
    templateUrl: './ljslcrkmxcomponent.html',
    styleUrls: ['./ljslcrkmxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'TQCKWH-kxr6-component_tqckwh_ljslcrkmx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2807tqckwhDGMOMGLLJJCKGLSLCRKRepository },
        Modalcontainer2807tqckwhLangService,
        { provide: NAMESPACE, useValue: 'TQCKWH-kxr6-component_tqckwh' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer2807tqckwhLjslcrkmxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2807tqckwhLjslcrkmxComponentViewmodelUIState },
        TQCKWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer2807tqckwhLjslcrkmxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhljslcrkmxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhljslcrkmxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhrootviewmodelbatchDelete1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhmomIsSpecialUseFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhljslcrkmxcomponentviewmodelmomIsSpecialUseFieldValueChanged1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhmomIsSpecialUseValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2807tqckwhljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21Handler, multi: true },
        ]
})
export class Modalcontainer2807tqckwhLjslcrkmxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_ljslcrkmxDataGrid')
    dataGrid_ljslcrkmxDataGrid: DatagridComponent;
    dataGrid_ljslcrkmxColumns =[];
    @ViewChild('dataGrid_ljslcrkmxmomIsSpecialUseTemplate') dataGrid_ljslcrkmxmomIsSpecialUseTemplate: TemplateRef<any>;

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer2807tqckwhLjslcrkmxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2807tqckwhLangService,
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg',
                    field: 'momMaterialId.momMaterialId_MomMaterialName',
                    width: 300,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'LJSLCRKMX.momMaterialId_MomMaterialId_MomMaterialName',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialId.momMaterialId_MomMaterialName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'momMaterialId.momMaterialId':'momMaterialId.momMaterialId','momMaterialId.momMaterialId_MomMaterialCode':'momMaterialId.momMaterialId_MomMaterialCode','momMaterialId.momMaterialId_MomMaterialName':'momMaterialId.momMaterialId_MomMaterialName','momMaterialId.momMaterialId_MomSpecifications':'momMaterialId.momMaterialId_MomSpecifications','momMaterialId.momMaterialId_MomMark':'momMaterialId.momMaterialId_MomMark','id':'momBy9,momOutboundId','momMaterialId.momMaterialId_MomUnit':'momMaterialId.momMaterialId_MomUnit','momInspectionCode':'momInspectionCode','momBakingCount':'momBakingCount','momIsSpecialUse':'momIsSpecialUse','momGoodsAllocationId.momGoodsAllocationId':'momGoodsAllocation.momGoodsAllocation','momGoodsAllocationId.momGoodsAllocation_MomGoodsAllocation':'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation','momReservoirAreaId.momReservoirAreaId':'momReservoirArea.momReservoirArea','momReservoirAreaId.momReservoirAreaId_MomReservoirAreaName':'momReservoirArea.momReservoirArea_MomReservoirAreaName','momPeriodValidity':'momPeriodValidity','momPhysicallnventory':'momBy1'},
                            "expandLevel":-1,
                            "showNavigation": true,
                            "cascadeStatus": 'enable',
                            "multipleChoiceSeparator": ',',
                            "useNewLayout": false,
                            "enableMultiFieldSearch": false,
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable": false,
                            "enableCascade": false,
                            "showSelected": false,
                            "quickSelect": {
                                "enable": false,
                                "showItemsCount": 10,
                                "showMore": true
                            },
                            "useFavorite": true,
                            "enableFullTree": false,
                            "enableClear": false,
                            "loadTreeDataType": 'default',
                            "useTip": false,
                            "selectFirstInNav": false,
                            "loadDataWhenOpen": true,
                            "title": this.langService.transform("modalcontainer_2807_tqckwh_GridField/momMaterialId_MomMaterialId_MomMaterialName_67d04585_5vyg/editor/LookupEdit/momMaterialId_MomMaterialId_MomMaterialName_67d04585_tomn/dialogTitle", this.lang, ""),
                            "nosearch": true,
                            "maxLength": 99,
                            "context": {
                                "enableExtendLoadMethod": false
                            },
                            "dictPicking": this.momMaterialIdMomMaterialIdMomMaterialName67d04585TomnLookupPicking,
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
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
                    id: 'momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7',
                    field: 'momMaterialId.momMaterialId_MomMaterialCode',
                    width: 300,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_v4s7", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMaterialCode_c4f0e408_achx","title":"物料编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomMark_b0466668_4z4d',
                    field: 'momMaterialId.momMaterialId_MomMark',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomMark_b0466668_4z4d", this.lang, "牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomMark_b0466668_ignu","title":"牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99',
                    field: 'momMaterialId.momMaterialId_MomUnit',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_3s99", this.lang, "单位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomUnit_f8cfd1ad_l2bk","title":"单位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs',
                    field: 'momMaterialId.momMaterialId_MomSpecifications',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momMaterialId_MomMaterialId_MomSpecifications_971e63b3_1zgs", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momMaterialId_MomMaterialId_MomSpecifications_971e63b3_t0n9","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momInspectionCode_694b0801_w8m2',
                    field: 'momInspectionCode',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momInspectionCode_694b0801_w8m2", this.lang, "检验编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInspectionCode_694b0801_57m8","title":"检验编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momPeriodValidity_653aaf90_jzk8',
                    field: 'momPeriodValidity',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momPeriodValidity_653aaf90_jzk8", this.lang, "有效期"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momPeriodValidity_653aaf90_0wnm","title":"有效期","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1,"firstDayOfWeek":"mo"}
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
                    id: 'momBakingCount_bd51b3d9_eljk',
                    field: 'momBakingCount',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momBakingCount_bd51b3d9_eljk", this.lang, "烘焙次数"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momBakingCount_bd51b3d9_xzj1","title":"烘焙次数","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":0,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                },
                {
                    id: 'momBy1_61742e5d_299j',
                    field: 'momBy1',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momBy1_61742e5d_299j", this.lang, "实物库存"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBy1_61742e5d_bfj5","title":"实物库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":255}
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
                    id: 'momQuantity_5274269d_9o56',
                    field: 'momQuantity',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momQuantity_5274269d_9o56", this.lang, "出库数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momQuantity_5274269d_2ija","title":"出库数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu',
                    field: 'momGoodsAllocation.momGoodsAllocation_MomGoodsAllocation',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_bwvu", this.lang, "货位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_b4295bf3_rwyz","title":"货位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    readonly: true,
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r',
                    field: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_2z0r", this.lang, "库区名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momReservoirArea_MomReservoirArea_MomReservoirAreaName_8449a5ed_kncf","title":"库区名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momIsSpecialUse_95bb842d_hq27',
                    field: 'momIsSpecialUse',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momIsSpecialUse_95bb842d_hq27", this.lang, "是否专用"),
                    dataType: 'enum',
                    template: this.dataGrid_ljslcrkmxmomIsSpecialUseTemplate,
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momIsSpecialUse_95bb842d_mtmn","title":"是否专用","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"valueChange":this.viewModel.momIsSpecialUseValueChanged,"data":[{"value": "0","name": this.langService.transform("modalcontainer_2807_tqckwh_GridField/momIsSpecialUse_95bb842d_hq27/enumData/0", this.lang, "否")},{"value": "1","name": this.langService.transform("modalcontainer_2807_tqckwh_GridField/momIsSpecialUse_95bb842d_hq27/enumData/1", this.lang, "是")}],"autoWidth":true,"showDisabledItem":true}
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
                                    "name": this.langService.transform("modalcontainer_2807_tqckwh_GridField/momIsSpecialUse_95bb842d_hq27/enumData/0", this.lang, "否")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("modalcontainer_2807_tqckwh_GridField/momIsSpecialUse_95bb842d_hq27/enumData/1", this.lang, "是")
                                }]
                        }
                    }
                },
                {
                    id: 'momJobNumber_9749537c_pnhq',
                    field: 'momJobNumber',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momJobNumber_9749537c_pnhq", this.lang, "工号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'LJSLCRKMX.momJobNumber',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momJobNumber',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'momPartsDrawingNumber':'momComponentDrawing','momJobNumber':'momJobNumber'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_2807_tqckwh_GridField/momJobNumber_9749537c_pnhq/editor/LookupEdit/momJobNumber_9749537c_6arg/dialogTitle", this.lang, "工号"),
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
                    readonly: (rowData) => {
                return this.viewModel.expression.eval('9749537c-bd52-432d-98d8-add447a88f7d_readonly', this.viewModel, rowData);
            },
                    visible: true,
                    allowGrouping: true,
                    filter: false,
                    formatter: {}
                },
                {
                    id: 'momComponentDrawing_d45c6f8a_t3ms',
                    field: 'momComponentDrawing',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momComponentDrawing_d45c6f8a_t3ms", this.lang, "部件图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momComponentDrawing_d45c6f8a_bu9y","title":"部件图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momWorkOrderRemarks_2b76e3ac_05ag',
                    field: 'momWorkOrderRemarks',
                    width: 200,
                    title: this.langService.transform("modalcontainer_2807_tqckwh_momWorkOrderRemarks_2b76e3ac_05ag", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momWorkOrderRemarks_2b76e3ac_ek50","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":4000}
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
    momMaterialIdMomMaterialIdMomMaterialName67d04585TomnLookupPicking = (data) => {
        return this.viewModel.ljslcrkmxcomponentviewmodelmomMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging21.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    dataGrid_ljslcrkmxRowStyle= (rowData) => {
    return {
        style: {
            "font-size": "20px",
        }
    };
}
    dataGrid_ljslcrkmxlineNumberTitle = this.langService.transform("modalcontainer_2807_tqckwh_DataGrid/dataGrid_ljslcrkmx/lineNumberTitle", this.lang, "");
}