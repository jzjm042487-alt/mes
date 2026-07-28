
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

import { Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodel } from '../../viewmodels/dgmomglhcdymxcomponentviewmodel';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository } from '../../models/dgmomglhcdyrepository';
import { Modalcontainer0985designatedweldingmaterialsubstitutionLangService } from '../../lang/lang-pipe';

import { Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodelForm } from '../../viewmodels/form/dgmomglhcdymxcomponentviewmodelform';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodelUIState } from '../../viewmodels/uistate/dgmomglhcdymxcomponentviewmodeluistate';
import { Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxAddItem1Handler } from '../../viewmodels/handlers/dgmomglhcdymxadditem1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxRemoveItem1Handler } from '../../viewmodels/handlers/dgmomglhcdymxremoveitem1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1Handler } from '../../viewmodels/handlers/dgmomglhcdymxcomponentviewmodelbatchappendbypathbasedonhelpselections1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxcomponentviewmodelcheckCurrentRow1Handler } from '../../viewmodels/handlers/dgmomglhcdymxcomponentviewmodelcheckcurrentrow1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxcomponentviewmodelopenHiddenHelp1Handler } from '../../viewmodels/handlers/dgmomglhcdymxcomponentviewmodelopenhiddenhelp1handler';
import { Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/rootviewmodelbatchdelete1handler';

@Component({
    selector: 'app-dgmomglhcdymxcomponent',
    templateUrl: './dgmomglhcdymxcomponent.html',
    styleUrls: ['./dgmomglhcdymxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DesignatedWeldingMaterialSubstitution-8k7q-component_designatedweldingmaterialsubstitution_dgmomglhcdymx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository },
        Modalcontainer0985designatedweldingmaterialsubstitutionLangService,
        { provide: NAMESPACE, useValue: 'DesignatedWeldingMaterialSubstitution-8k7q-component_designatedweldingmaterialsubstitution' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxcomponentviewmodelbatchAppendByPathBasedOnHelpSelections1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxcomponentviewmodelcheckCurrentRow1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutiondgmomglhcdymxcomponentviewmodelopenHiddenHelp1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionrootviewmodelbatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_dgmomglhcdymxDataGrid')
    dataGrid_dgmomglhcdymxDataGrid: DatagridComponent;
    dataGrid_dgmomglhcdymxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer0985designatedweldingmaterialsubstitutionDgmomglhcdymxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0985designatedweldingmaterialsubstitutionLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_dgmomglhcdymxDataGrid);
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
        this.dataGrid_dgmomglhcdymxColumns =[
            [
                {
                    id: 'momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5',
                    field: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5", this.lang, "物料编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.LOOKUP,
                        options: {
                            "type": 'EditorTypes.LOOKUP',
                            "uri": 'DGMOMGLHCDYMX.momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode',
                            "readonly": false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialCode',
                            "valueField": 'id',
                            "pagination": null,
                            "pageIndex": null,
                            "displayType": 'List',
                            "mapFields": {'id':'momSubstituteMateriallD.momSubstituteMateriallD','momMaterialCode':'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialCode','momMark':'momSubstituteMateriallD.momSubstituteMateriallD_MomMark','momSpecifications':'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications','momMaterialName':'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName'},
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
                            "enableClear": true,
                            "loadTreeDataType": 'default',
                            "useTip": false,
                            "selectFirstInNav": false,
                            "loadDataWhenOpen": true,
                            "title": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_GridField/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qph5/editor/LookupEdit/momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialCode_12b9f3ec_qzhu/dialogTitle", this.lang, ""),
                            "nosearch": false,
                            "context": {
                                "enableExtendLoadMethod": true
                            },
                            "isRecordSize": false,
                            "pageSize": 20,
                            "pageList": [10,20,30,50],
                            "viewType": 'text'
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
                    id: 'momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq',
                    field: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMaterialName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_vmlq", this.lang, "物料名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momSubstituteMateriallD_MomSubstituteMateriallD_MomMaterialName_867055c4_9lgi","title":"物料名称","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7',
                    field: 'momSubstituteMateriallD.momSubstituteMateriallD_MomMark',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_igs7", this.lang, "物料牌号"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momSubstituteMateriallD_MomSubstituteMateriallD_MomMark_34db566c_pbac","title":"物料牌号","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42',
                    field: 'momSubstituteMateriallD.momSubstituteMateriallD_MomSpecifications',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_rx42", this.lang, "物料规格"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momSubstituteMateriallD_MomSubstituteMateriallD_MomSpecifications_62e2d1d2_txc9","title":"物料规格","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":99}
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
                    id: 'momNotes_08ac6116_s66x',
                    field: 'momNotes',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_momNotes_08ac6116_s66x", this.lang, "备注"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTAREA,
                        options: {"id":"momNotes_08ac6116_4dzq","title":"备注","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTAREA","editType":"default","enableWordCount":false,"countType":"surplus","onlyShowInDialog":false}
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
                    id: 'momTime_9cc0c11d_595e',
                    field: 'momTime',
                    width: 120,
                    title: this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_momTime_9cc0c11d_595e", this.lang, "新增时间"),
                    dataType: 'datetime',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.DATEPICKER,
                        options: {"id":"momTime_9cc0c11d_r9v4","title":"新增时间","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.DATEPICKER","format":"yyyy-MM-dd","dateRange":false,"showTime":true,"showType":1,"dateFormat":"yyyy-MM-dd HH:mm:ss","returnFormat":"yyyy-MM-dd HH:mm:ss","placeholder":"","showWeekNumbers":false,"dateRangeDatesDelimiter":"~","editable":true,"linkedLabelEnabled":false,"linkedLabelClick":"","hourStep":1,"minuteStep":1,"secondStep":1,"firstDayOfWeek":"mo"}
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
                    visible: false,
                    allowGrouping: true,
                    filter: false,
                    formatter: {"type":"datetime","options":{"format":"yyyy-MM-dd HH:mm:ss"}}
                }
            ]
        ]; 
        this.viewModel.dataGrid_dgmomglhcdymxColumns= this.dataGrid_dgmomglhcdymxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_dgmomglhcdymxColumns";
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
    dataGrid_dgmomglhcdymxlineNumberTitle = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_DataGrid/dataGrid_dgmomglhcdymx/lineNumberTitle", this.lang, "");
}