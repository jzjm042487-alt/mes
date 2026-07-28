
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

import { Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodel } from '../../viewmodels/unweldtemsmscomponentviewmodel';
import { Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsRepository } from '../../models/unconvenlweldtemsrepository';
import { Modalcontainer6772unweldtesymhqycardLangService } from '../../lang/lang-pipe';

import { Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodelForm } from '../../viewmodels/form/unweldtemsmscomponentviewmodelform';
import { Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodelUIState } from '../../viewmodels/uistate/unweldtemsmscomponentviewmodeluistate';
import { Modalcontainer6772unweldtesymhqycardunweldtemsmsAddItem1Handler } from '../../viewmodels/handlers/unweldtemsmsadditem1handler';
import { Modalcontainer6772unweldtesymhqycardunweldtemsmsRemoveItem1Handler } from '../../viewmodels/handlers/unweldtemsmsremoveitem1handler';
import { Modalcontainer6772unweldtesymhqycardrootBatchDelete1Handler } from '../../viewmodels/handlers/rootbatchdelete1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-unweldtemsmscomponent',
    templateUrl: './unweldtemsmscomponent.html',
    styleUrls: ['./unweldtemsmscomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'UnWeldTesymhqyCard-47ae-component_unweldtesymhqycard_unweldtemsms-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsRepository },
        Modalcontainer6772unweldtesymhqycardLangService,
        { provide: NAMESPACE, useValue: 'UnWeldTesymhqyCard-47ae-component_unweldtesymhqycard' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6772unweldtesymhqycardunweldtemsmsAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6772unweldtesymhqycardunweldtemsmsRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6772unweldtesymhqycardrootBatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_unweldtemsmsDataGrid')
    dataGrid_unweldtemsmsDataGrid: DatagridComponent;
    dataGrid_unweldtemsmsColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer6772unweldtesymhqycardUnweldtemsmsComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6772unweldtesymhqycardLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_unweldtemsmsDataGrid);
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
        this.dataGrid_unweldtemsmsColumns =[
            [
                {
                    id: 'momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z',
                    field: 'momWeldType.momWeldType_MomWeldTypeName',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z", this.lang, "焊缝类型"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'UnWeldTemsms.momWeldType_MomWeldType_MomWeldTypeName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momWeldTypeName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momWeldType.momWeldType','momWeldTypeName':'momWeldType.momWeldType_MomWeldTypeName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_6772_unweldtesymhqycard_GridField/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_w79z/editor/LookupEdit/momWeldType_MomWeldType_MomWeldTypeName_3d4df132_dl6p/dialogTitle", this.lang, "焊缝类型"),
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
                    id: 'momWeldCode_c5ff1e58_hmjg',
                    field: 'momWeldCode',
                    width: 180,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momWeldCode_c5ff1e58_hmjg", this.lang, "焊缝编码"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momWeldCode_c5ff1e58_71np","title":"焊缝编码","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
                    id: 'momWeldNum_e6145588_719n',
                    field: 'momWeldNum',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momWeldNum_e6145588_719n", this.lang, "焊缝数量"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"momWeldNum_e6145588_sjae","title":"焊缝数量","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                    id: 'momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1',
                    field: 'momWoodMaterial.momWoodMaterial_MomMaterialQuality',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1", this.lang, "母材材质"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'UnWeldTemsms.momWoodMaterial_MomWoodMaterial_MomMaterialQuality',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialQuality',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momWoodMaterial.momWoodMaterial','momMaterialQuality':'momWoodMaterial.momWoodMaterial_MomMaterialQuality'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_6772_unweldtesymhqycard_GridField/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_0yk1/editor/LookupEdit/momWoodMaterial_MomWoodMaterial_MomMaterialQuality_9fd1946d_od2t/dialogTitle", this.lang, "母材材质"),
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
                    id: 'momWoodMaterialWJ_5ac207d3_fpl0',
                    field: 'momWoodMaterialWJ',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momWoodMaterialWJ_5ac207d3_fpl0", this.lang, "母材外径"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momWoodMaterialWJ_5ac207d3_eopq","title":"母材外径","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
                    id: 'momWoodMaterialBH_4ee1ceb8_iw9x',
                    field: 'momWoodMaterialBH',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momWoodMaterialBH_4ee1ceb8_iw9x", this.lang, "母材壁厚"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momWoodMaterialBH_4ee1ceb8_kgew","title":"母材壁厚","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
                    id: 'momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h',
                    field: 'momSonMaterial.momSonMaterial_MomMaterialQuality',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h", this.lang, "子材材质"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'UnWeldTemsms.momSonMaterial_MomSonMaterial_MomMaterialQuality',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momMaterialQuality',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momSonMaterial.momSonMaterial','momMaterialQuality':'momSonMaterial.momSonMaterial_MomMaterialQuality'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_6772_unweldtesymhqycard_GridField/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_x97h/editor/LookupEdit/momSonMaterial_MomSonMaterial_MomMaterialQuality_47884c7e_rbj0/dialogTitle", this.lang, "子材材质"),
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
                    id: 'momSonMaterialWJ_2a02a411_eb7i',
                    field: 'momSonMaterialWJ',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momSonMaterialWJ_2a02a411_eb7i", this.lang, "子材外径"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momSonMaterialWJ_2a02a411_tg2m","title":"子材外径","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
                    id: 'momSonMaterialBH_29482a36_n0qp',
                    field: 'momSonMaterialBH',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momSonMaterialBH_29482a36_n0qp", this.lang, "子材壁厚"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momSonMaterialBH_29482a36_pvcr","title":"子材壁厚","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
                    id: 'momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj',
                    field: 'momInspectionNode.momInspectionNode_MomTsNode',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj", this.lang, "探伤节点"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'UnWeldTemsms.momInspectionNode_MomInspectionNode_MomTsNode',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momTsNode',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momInspectionNode.momInspectionNode','momTsNode':'momInspectionNode.momInspectionNode_MomTsNode'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_78oj/editor/LookupEdit/momInspectionNode_MomInspectionNode_MomTsNode_5ebbf0a6_wn8t/dialogTitle", this.lang, "探伤节点"),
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
                    id: 'momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer',
                    field: 'momInspectionType.momInspectionType_MomTsMethod',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer", this.lang, "探伤方式"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'UnWeldTemsms.momInspectionType_MomInspectionType_MomTsMethod',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momTsMethod',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'momInspectionType.momInspectionType','momTsMethod':'momInspectionType.momInspectionType_MomTsMethod'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_6772_unweldtesymhqycard_GridField/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_vaer/editor/LookupEdit/momInspectionType_MomInspectionType_MomTsMethod_f8361dc0_4ktz/dialogTitle", this.lang, "探伤方式"),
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
                    id: 'momBreakagePattern_c7365027_zxwz',
                    field: 'momBreakagePattern',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momBreakagePattern_c7365027_zxwz", this.lang, "坡口形式"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momBreakagePattern_c7365027_pq49","title":"坡口形式","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
                    id: 'momWeldingMethod_7418da97_38o4',
                    field: 'momWeldingMethod',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momWeldingMethod_7418da97_38o4", this.lang, "焊接方法"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momWeldingMethod_7418da97_effg","title":"焊接方法","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
                    id: 'momInspectionper_95c47cd3_nnpi',
                    field: 'momInspectionper',
                    width: 150,
                    title: this.langService.transform("modalcontainer_6772_unweldtesymhqycard_momInspectionper_95c47cd3_nnpi", this.lang, "探伤比例"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.TEXTBOX,
                        options: {"id":"momInspectionper_95c47cd3_edlb","title":"探伤比例","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.TEXTBOX","isPassword":false,"maxLength":360}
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
        this.viewModel.dataGrid_unweldtemsmsColumns= this.dataGrid_unweldtemsmsColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_unweldtemsmsColumns";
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
    dataGrid_unweldtemsmslineNumberTitle = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_DataGrid/dataGrid_unweldtemsms/lineNumberTitle", this.lang, "");
}