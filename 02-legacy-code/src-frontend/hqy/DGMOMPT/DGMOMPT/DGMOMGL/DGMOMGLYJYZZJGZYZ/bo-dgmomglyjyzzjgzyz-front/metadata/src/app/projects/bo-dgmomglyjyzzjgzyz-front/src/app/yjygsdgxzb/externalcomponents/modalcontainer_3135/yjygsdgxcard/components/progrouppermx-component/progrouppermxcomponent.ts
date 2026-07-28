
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

import { Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodel } from '../../viewmodels/progrouppermxcomponentviewmodel';
import { Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository } from '../../models/dgmomglyjygsdgxrepository';
import { Modalcontainer3135yjygsdgxcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodelForm } from '../../viewmodels/form/progrouppermxcomponentviewmodelform';
import { Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodelUIState } from '../../viewmodels/uistate/progrouppermxcomponentviewmodeluistate';
import { Modalcontainer3135yjygsdgxcardprogrouppermxAddItem1Handler } from '../../viewmodels/handlers/progrouppermxadditem1handler';
import { Modalcontainer3135yjygsdgxcardprogrouppermxRemoveItem1Handler } from '../../viewmodels/handlers/progrouppermxremoveitem1handler';
import { Modalcontainer3135yjygsdgxcardprogrouppermxcomponentviewmodelbatchDelete1Handler } from '../../viewmodels/handlers/progrouppermxcomponentviewmodelbatchdelete1handler';

@Component({
    selector: 'app-progrouppermxcomponent',
    templateUrl: './progrouppermxcomponent.html',
    styleUrls: ['./progrouppermxcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'yjygsdgxcard-lopk-component_yjygsdgxcard_progrouppermx-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer3135yjygsdgxcardDGMOMGLYJYGSDGXRepository },
        Modalcontainer3135yjygsdgxcardLangService,
        { provide: NAMESPACE, useValue: 'yjygsdgxcard-lopk-component_yjygsdgxcard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: GRID_SETTINGS_HTTP, useClass: BefLookupRestService },
        { provide: Form, useClass: Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodelForm },
        { provide: UIState, useClass: Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3135yjygsdgxcardprogrouppermxAddItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3135yjygsdgxcardprogrouppermxRemoveItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer3135yjygsdgxcardprogrouppermxcomponentviewmodelbatchDelete1Handler, multi: true },
        ]
})
export class Modalcontainer3135yjygsdgxcardProgrouppermxComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('dataGrid_progrouppermxDataGrid')
    dataGrid_progrouppermxDataGrid: DatagridComponent;
    dataGrid_progrouppermxColumns =[];

    @HostBinding('class')
    cls = 'f-struct-is-subgrid ';
    public viewModel: Modalcontainer3135yjygsdgxcardProgrouppermxComponentViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer3135yjygsdgxcardLangService,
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
            this.focusInvalidService.focusGridCell(verifyInformations, this.dataGrid_progrouppermxDataGrid);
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
        this.dataGrid_progrouppermxColumns =[
            [
                {
                    id: 'teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh',
                    field: 'teamGroup.teamGroup_MomTeamName',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3135_yjygsdgxcard_teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh", this.lang, "班组名称"),
                    dataType: 'string',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.COMBOLOOKUP,
                        options: {
                            "type": 'EditorTypes.COMBOLOOKUP',
                            "uri": 'progrouppermx.teamGroup_TeamGroup_MomTeamName',
                            "readonly":false,
                            "idField": 'id',
                            "singleSelect": true,
                            "textField": 'momTeamName',
                            "valueField": 'id',
                            "pagination": null,
                            "pageSize": 20,
                            "pageIndex": null,
                            "displayType": 'LOOKUPLIST',
                            "mapFields": {'id':'teamGroup.teamGroup','momTeamName':'teamGroup.teamGroup_MomTeamName'},
                            "showNavigation": true,
                            "expandLevel":-1,
                            "separator":",",
                            "navTreeToList": false,
                            "treeToList": false,
                            "editable":true,
                            "useFavorite":true,
                            "enableFullTree":false,
                            "loadTreeDataType":'default',
                            "title": this.langService.transform("modalcontainer_3135_yjygsdgxcard_GridField/teamGroup_TeamGroup_MomTeamName_d9584a6f_e9lh/editor/LookupEdit/teamGroup_TeamGroup_MomTeamName_d9584a6f_tsip/dialogTitle", this.lang, "班组名称"),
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
                    id: 'distributionRatio_ce0c1fd1_ulni',
                    field: 'distributionRatio',
                    width: 120,
                    title: this.langService.transform("modalcontainer_3135_yjygsdgxcard_distributionRatio_ce0c1fd1_ulni", this.lang, "分配比例"),
                    dataType: 'number',
                    align: 'left',
                    halign: 'left',
                    valign: 'middle',
                    isMultilingualField: false,
                    editor: {
                        type: EditorTypes.NUMBERBOX,
                        options: {"id":"distributionRatio_ce0c1fd1_irup","title":"分配比例","placeHolder":"","readonly":false,"localization":null,"localizationType":null,"type":"EditorTypes.NUMBERBOX","precision":2,"step":1,"min":0,"canNull":true,"bigNumber":false,"showButton":true,"showZero":true}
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
                }
            ]
        ]; 
        this.viewModel.dataGrid_progrouppermxColumns= this.dataGrid_progrouppermxColumns;
        this.viewModel.dataGridColumnsName= "dataGrid_progrouppermxColumns";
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
    dataGrid_progrouppermxlineNumberTitle = this.langService.transform("modalcontainer_3135_yjygsdgxcard_DataGrid/dataGrid_progrouppermx/lineNumberTitle", this.lang, "");
}