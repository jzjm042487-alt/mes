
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

import { DgmomglsymgjgzcrkmxbComponentViewmodel } from '../../viewmodels/dgmomglsymgjgzcrkmxbcomponentviewmodel';
import { DGMOMGLSYMGJGZCRKBRepository } from '../../models/dgmomglsymgjgzcrkbrepository';
import { LangService } from '../../lang/lang-pipe';

import { DgmomglsymgjgzcrkmxbComponentViewmodelForm } from '../../viewmodels/form/dgmomglsymgjgzcrkmxbcomponentviewmodelform';
import { DgmomglsymgjgzcrkmxbComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglsymgjgzcrkmxbcomponentviewmodeluistate';
import { dgmomglsymgjgzcrkmxbAddItem1Handler } from '../../viewmodels/handlers/dgmomglsymgjgzcrkmxbadditem1handler';
import { dgmomglsymgjgzcrkmxbRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglsymgjgzcrkmxbremoveitem1handler';

@Component({
    selector: 'app-dgmomglsymgjgzcrkmxbcomponent',
    templateUrl: './dgmomglsymgjgzcrkmxbcomponent.html',
    styleUrls: ['./dgmomglsymgjgzcrkmxbcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'dgmomglsymgjgzcrkmxb-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMGJGZCRKBRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: DgmomglsymgjgzcrkmxbComponentViewmodelForm },
        { provide: UIState, useClass: DgmomglsymgjgzcrkmxbComponentViewmodelUIState },
        { provide: ViewModel, useClass: DgmomglsymgjgzcrkmxbComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglsymgjgzcrkmxbAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: dgmomglsymgjgzcrkmxbRemoveItem1Handler, multi: true },
        ]
})
export class DgmomglsymgjgzcrkmxbComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglsymgjgzcrkmxbDataGrid')
    dataGrid_dgmomglsymgjgzcrkmxbDataGrid: DatagridComponent;
    dataGrid_dgmomglsymgjgzcrkmxbColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: DgmomglsymgjgzcrkmxbComponentViewmodel;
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglsymgjgzcrkmxbDataGrid);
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
        this.dataGrid_dgmomglsymgjgzcrkmxbColumns =[
            [
                {
                    id: 'momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6',
                    field: 'momToolinaId.momToolinaId_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_ujx6", this.lang, "物料编码/图号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momToolinaId_MomToolinaId_MomMaterialCode_d71bc940_5lvx","title":"物料编码/图号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy',
                    field: 'momToolinaId.momToolinaId_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_adqy", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momToolinaId_MomToolinaId_MomMaterialName_34dc43b8_rjf3","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momDistributionStatus_b43bf692_bmt8',
                    field: 'momDistributionStatus',
                    width: 120,
                    title: this.langService.transform("momDistributionStatus_b43bf692_bmt8", this.lang, "发放状态"),
                    dataType: 'enum',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLIST,
                        options: {"id":"momDistributionStatus_b43bf692_aahc","title":"发放状态","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.COMBOLIST","editable":false,"idField":"value","enableClear":false,"textField":"name","nosearch":false,"maxLength":null,"uri":"","multiSelect":false,"data":[{"value": "0","name": this.langService.transform("GridField/momDistributionStatus_b43bf692_bmt8/enumData/0", this.lang, "未发放")},{"value": "1","name": this.langService.transform("GridField/momDistributionStatus_b43bf692_bmt8/enumData/1", this.lang, "部分发放")},{"value": "2","name": this.langService.transform("GridField/momDistributionStatus_b43bf692_bmt8/enumData/2", this.lang, "已发放")}],"autoWidth":true,"showDisabledItem":true}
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
                                    "name": this.langService.transform("GridField/momDistributionStatus_b43bf692_bmt8/enumData/0", this.lang, "未发放")
                                },
                                {
                                    "value": "1",
                                    "name": this.langService.transform("GridField/momDistributionStatus_b43bf692_bmt8/enumData/1", this.lang, "部分发放")
                                },
                                {
                                    "value": "2",
                                    "name": this.langService.transform("GridField/momDistributionStatus_b43bf692_bmt8/enumData/2", this.lang, "已发放")
                                }]
                        }
                    }
                },
                {
                    id: 'momApplicant_fb580753_39hk',
                    field: 'momApplicant',
                    width: 120,
                    title: this.langService.transform("momApplicant_fb580753_39hk", this.lang, "申请人"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momApplicant_fb580753_x836","title":"申请人","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw',
                    field: 'momToolinaId.momToolinaId_MomMaterialType',
                    width: 120,
                    title: this.langService.transform("momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_frpw", this.lang, "物料类型"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momToolinaId_MomToolinaId_MomMaterialType_f4aabe0d_7tqy","title":"物料类型","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momAssignmentGroup_061d134a_8wlc',
                    field: 'momAssignmentGroup',
                    width: 120,
                    title: this.langService.transform("momAssignmentGroup_061d134a_8wlc", this.lang, "申领班组"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momAssignmentGroup_061d134a_fymf","title":"申领班组","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e',
                    field: 'momToolinaId.momToolinaId_MomModelNumber',
                    width: 120,
                    title: this.langService.transform("momToolinaId_MomToolinaId_MomModelNumber_2162e35b_oj8e", this.lang, "型号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momToolinaId_MomToolinaId_MomModelNumber_2162e35b_647x","title":"型号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz',
                    field: 'momToolinaId.momToolinaId_MomSpecification',
                    width: 120,
                    title: this.langService.transform("momToolinaId_MomToolinaId_MomSpecification_d6857d8e_vxjz", this.lang, "规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momToolinaId_MomToolinaId_MomSpecification_d6857d8e_s80t","title":"规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":100}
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
                    id: 'momToolinaId_MomToolinaId_MomType_500fc48f_swop',
                    field: 'momToolinaId.momToolinaId_MomType',
                    width: 120,
                    title: this.langService.transform("momToolinaId_MomToolinaId_MomType_500fc48f_swop", this.lang, "分类"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momToolinaId_MomToolinaId_MomType_500fc48f_4cui","title":"分类","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c',
                    field: 'momToolinaId.momToolinaId_MomUnit',
                    width: 120,
                    title: this.langService.transform("momToolinaId_MomToolinaId_MomUnit_17e96ad9_4l2c", this.lang, "单位"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momToolinaId_MomToolinaId_MomUnit_17e96ad9_12sr","title":"单位","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":36}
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
                    id: 'momNumber_c054a830_r6u0',
                    field: 'momNumber',
                    width: 120,
                    title: this.langService.transform("momNumber_c054a830_r6u0", this.lang, "数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momNumber_c054a830_24gk","title":"数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momDistributionNumber_aa6ac8c2_2yfa',
                    field: 'momDistributionNumber',
                    width: 120,
                    title: this.langService.transform("momDistributionNumber_aa6ac8c2_2yfa", this.lang, "发放数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momDistributionNumber_aa6ac8c2_hbo2","title":"发放数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi',
                    field: 'momGJKCId.momGJKCId_MomPhysicalInventory',
                    width: 120,
                    title: this.langService.transform("momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_hcoi", this.lang, "实物库存"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momGJKCId_MomGJKCId_MomPhysicalInventory_15e929fd_7p0h","title":"实物库存","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomglsymgjgzcrkmxbColumns= this.dataGrid_dgmomglsymgjgzcrkmxbColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglsymgjgzcrkmxbColumns";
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
    dataGrid_dgmomglsymgjgzcrkmxblineNumberTitle = this.langService.transform("DataGrid/dataGrid_dgmomglsymgjgzcrkmxb/lineNumberTitle", this.lang, "");
}