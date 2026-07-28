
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

import { ExceptionHandler } from '@farris/command-services';
import { FrameworkSessionService, UriService } from '@farris/bef';
import { FrameworkService } from '@gsp-sys/rtf-common';
import { ApplicationParamService } from '@farris/command-services';
import { EventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { AppContext, FORM_ID,  PARAM_TYPE_TRANSFORM_TOKEN } from '@farris/devkit';
import { BE_SESSION_HANDLING_STRATEGY_TOKEN } from '@farris/bef';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { RootViewmodel } from '../../viewmodels/rootviewmodel';
import { QTRKVORepository } from '../../models/qtrkvorepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Search1Handler } from '../../viewmodels/handlers/search1handler';
import { RemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { View1Handler } from '../../viewmodels/handlers/view1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Filter1Handler } from '../../viewmodels/handlers/filter1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelsearch1Handler } from '../../viewmodels/handlers/rootviewmodelsearch1handler';
import { rootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { rootviewmodeltoolBarItemClick21Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick21handler';
import { QTRKLISTFrmControllerService as QTRKLISTFrmControllerService1 } from '../../services/qtrklist_frm_controller';
import { QTRKVOProxy } from '../../models/qtrkvoproxy';
import { Modalcontainer2114qthcrkwhRootComponent } from '../../externalcomponents/modalcontainer_2114/qthcrkwh/components/root-component/rootcomponent';
import { Modalcontainer2735qthcviewRootComponent } from '../../externalcomponents/modalcontainer_2735/qthcview/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_2114' : Modalcontainer2114qthcrkwhRootComponent,
    'modalcontainer_2735' : Modalcontainer2735qthcviewRootComponent
}

declare var System: any;
@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: QTRKVORepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        QTRKLISTFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '315e674b-ad11-48b7-ba5f-5c7150c3fc75' },
        QTRKVOProxy,
        QTRKVORepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
        { provide: WEBAPI_PREFIX_TOKEN, useFactory: resolveBasePath, deps:[ GSPFrameworkCommonService ] },
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,
        FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS,

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "c9ed1775-c839-4d48-9523-22826598bd6a" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: FARRIS_FORM_COMPONENTS, useValue: FORM_CONTROLS },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Search1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: RemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: View1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Filter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelsearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick21Handler, multi: true },
        ]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: RootViewmodel;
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
        private frameworkService: FrameworkService,
        private applicationParamsService: ApplicationParamService,
        private verifyService: VerifyDetailService,
        private stateMachine: StateMachine,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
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
        this.viewModel.verifycationChanged.subscribe((verifyInformations) => {
            if (verifyInformations.length) {
                this.verifyService.createVerify({
                    'parent': this.rootElement,
                    'verifyList': verifyInformations,
                    'showType': 'all',
                    'showList': true
                });
            } else {
                this.verifyService.clear();
            }
        });

        this.pageHeaderToolbarToolbarItems.forEach((toolbarItem) => {
            
            const transformText = this.langService.transform(toolbarItem.resourceId, this.lang, toolbarItem.text);
            if (transformText) {
                toolbarItem.text = transformText;
            }
        });
        this.applicationParamsService.parseParams(this.route, this.frameworkService, this.viewModel, () => {
            this.onFormLoad();
        })
                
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
        
        this.frameworkService = null;
        this.applicationParamsService = null;
        this.verifyService.clear();
        this.verifyService = null;
        this.stateMachine = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
        this.viewModel.rootviewmodelsearch1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("button-add", this.lang, "新增"),
        "resourceId": "button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("button-edit", this.lang, "编辑"),
        "resourceId": "button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("button-view", this.lang, "查看"),
        "resourceId": "button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("button-delete", this.lang, "删除"),
        "resourceId": "button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-200o",
        "text": this.langService.transform("toolBarItem-200o", this.lang, "复制"),
        "resourceId": "toolBarItem-200o",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-fken",
        "text": this.langService.transform("toolBarItem-fken", this.lang, "删除"),
        "resourceId": "toolBarItem-fken",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'toolBarItem-200o': false,
        'toolBarItem-fken': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': false,
        'button-view': false,
        'button-delete': false,
        'toolBarItem-200o': true,
        'toolBarItem-fken': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
            case 'toolBarItem-200o': 
                this.viewModel.rootviewmodeltoolBarItemClick1(args);
                break;
            case 'toolBarItem-fken': 
                this.viewModel.rootviewmodeltoolBarItemClick21(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    };
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "8917ea9e-f12a-4523-b2b3-16e33c706bed",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8917ea9e-f12a-4523-b2b3-16e33c706bed", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8917ea9e-f12a-4523-b2b3-16e33c706bed/placeHolder", this.lang, ""),
            "control": {"id":"8917ea9e-f12a-4523-b2b3-16e33c706bed","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "c29d130e-ed6c-4122-88b8-edccfe4f228f",
            "labelCode": "MomDocumentCode",
            "code": "MomDocumentCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c29d130e-ed6c-4122-88b8-edccfe4f228f", this.lang, "单据编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c29d130e-ed6c-4122-88b8-edccfe4f228f/placeHolder", this.lang, ""),
            "control": {"id":"c29d130e-ed6c-4122-88b8-edccfe4f228f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e64eb5cd-cec7-44cf-ab6f-b1f56fe19491", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e64eb5cd-cec7-44cf-ab6f-b1f56fe19491/placeHolder", this.lang, ""),
            "control": {"id":"e64eb5cd-cec7-44cf-ab6f-b1f56fe19491","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDocumentTime","endFieldCode":"MomDocumentTime"}
        },
        {
            "id": "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
            "labelCode": "MomWarehouse",
            "code": "MomWarehouse",
            "name": this.langService.transform("QueryScheme/query-scheme-1/27c2d0e8-817e-4675-a3b5-79c8c395e8f2", this.lang, "仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/27c2d0e8-817e-4675-a3b5-79c8c395e8f2/placeHolder", this.lang, ""),
            "control": {"id":"27c2d0e8-817e-4675-a3b5-79c8c395e8f2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
            "labelCode": "MomDocumentStatus",
            "code": "MomDocumentStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5", this.lang, "单据状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/control/enumValues/0", this.lang, "存草稿")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/control/enumValues/1", this.lang, "已完成")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/control/enumValues/2", this.lang, "已红冲")
                    }]
            }
        },
        {
            "id": "455ef979-9a40-456d-85b3-c45576de0ff8",
            "labelCode": "MomDocumentType",
            "code": "MomDocumentType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8", this.lang, "单据类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/0", this.lang, "申领入库")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/1", this.lang, "申领出库")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/2", this.lang, "退库")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/3", this.lang, "借出")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/4", this.lang, "借入")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/5", this.lang, "报损")
                    },
                    {
                        "value": "6",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/6", this.lang, "报溢")
                    },
                    {
                        "value": "7",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/7", this.lang, "其他入库")
                    },
                    {
                        "value": "8",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/8", this.lang, "其他出库")
                    },
                    {
                        "value": "9",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/455ef979-9a40-456d-85b3-c45576de0ff8/control/enumValues/9", this.lang, "其他车间出库")
                    }]
            }
        },
        {
            "id": "b338b112-b175-4d51-9d82-b3fae7217728",
            "labelCode": "MomTeamName",
            "code": "MomTeamName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b338b112-b175-4d51-9d82-b3fae7217728", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b338b112-b175-4d51-9d82-b3fae7217728/placeHolder", this.lang, ""),
            "control": {"id":"b338b112-b175-4d51-9d82-b3fae7217728","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
            "labelCode": "MomHandledBy",
            "code": "MomHandledBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9c5fb0df-077d-4162-89b5-9afa23e9a6a5", this.lang, "经手人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9c5fb0df-077d-4162-89b5-9afa23e9a6a5/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "QTRKVO.momHandledBy",
                "textField": "name",
                "valueField": "name",
                "idField": "id",
                "helpId": "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "9b97ac87-83f4-425d-8371-885e241103c4",
            "labelCode": "MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9b97ac87-83f4-425d-8371-885e241103c4", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9b97ac87-83f4-425d-8371-885e241103c4/placeHolder", this.lang, ""),
            "control": {"id":"9b97ac87-83f4-425d-8371-885e241103c4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a1a50c36-b741-49a7-b7b2-5968081a3607",
            "labelCode": "MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a1a50c36-b741-49a7-b7b2-5968081a3607", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a1a50c36-b741-49a7-b7b2-5968081a3607/placeHolder", this.lang, ""),
            "control": {"id":"a1a50c36-b741-49a7-b7b2-5968081a3607","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3a575126-1961-442e-9b5b-b79298a86c34",
            "labelCode": "MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3a575126-1961-442e-9b5b-b79298a86c34", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3a575126-1961-442e-9b5b-b79298a86c34/placeHolder", this.lang, ""),
            "control": {"id":"3a575126-1961-442e-9b5b-b79298a86c34","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
            "labelCode": "MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a42e5cbc-6251-4bb8-954c-468905e8cbf8", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a42e5cbc-6251-4bb8-954c-468905e8cbf8/placeHolder", this.lang, ""),
            "control": {"id":"a42e5cbc-6251-4bb8-954c-468905e8cbf8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c679e760-5c74-4304-a65a-d3e6fb9207e3",
            "labelCode": "MomUnit",
            "code": "MomUnit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c679e760-5c74-4304-a65a-d3e6fb9207e3", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c679e760-5c74-4304-a65a-d3e6fb9207e3/placeHolder", this.lang, ""),
            "control": {"id":"c679e760-5c74-4304-a65a-d3e6fb9207e3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bcd66eae-5faf-42c0-ab0a-8bd30b0bd199", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bcd66eae-5faf-42c0-ab0a-8bd30b0bd199/placeHolder", this.lang, ""),
            "control": {"id":"bcd66eae-5faf-42c0-ab0a-8bd30b0bd199","controltype":"text","require":false,"className":""}
        },
        {
            "id": "393dee1a-def1-4f51-b5f7-da5a70a46c6f",
            "labelCode": "MomPeriodValidity",
            "code": "MomPeriodValidity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/393dee1a-def1-4f51-b5f7-da5a70a46c6f", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/393dee1a-def1-4f51-b5f7-da5a70a46c6f/placeHolder", this.lang, ""),
            "control": {"id":"393dee1a-def1-4f51-b5f7-da5a70a46c6f","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomPeriodValidity","endFieldCode":"MomPeriodValidity"}
        },
        {
            "id": "f338b9a5-a21c-42a4-9c1f-44141405bd5a",
            "labelCode": "MomNumber",
            "code": "MomNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f338b9a5-a21c-42a4-9c1f-44141405bd5a", this.lang, "数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f338b9a5-a21c-42a4-9c1f-44141405bd5a/placeHolder", this.lang, ""),
            "control": {"id":"f338b9a5-a21c-42a4-9c1f-44141405bd5a","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "496823db-4e72-4265-9b5b-ed9f76102450",
            "labelCode": "MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/496823db-4e72-4265-9b5b-ed9f76102450", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/496823db-4e72-4265-9b5b-ed9f76102450/placeHolder", this.lang, ""),
            "control": {"id":"496823db-4e72-4265-9b5b-ed9f76102450","controltype":"text","require":false,"className":""}
        },
        {
            "id": "711d468f-f724-4135-bbd7-5254d7f7e7a8",
            "labelCode": "MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/711d468f-f724-4135-bbd7-5254d7f7e7a8", this.lang, "库区"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/711d468f-f724-4135-bbd7-5254d7f7e7a8/placeHolder", this.lang, ""),
            "control": {"id":"711d468f-f724-4135-bbd7-5254d7f7e7a8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f7e1726e-00e4-4cc4-bdbf-b2b39384a880",
            "labelCode": "MomIsSpecialUse",
            "code": "MomIsSpecialUse",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f7e1726e-00e4-4cc4-bdbf-b2b39384a880", this.lang, "是否专用"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f7e1726e-00e4-4cc4-bdbf-b2b39384a880/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "not",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f7e1726e-00e4-4cc4-bdbf-b2b39384a880/control/enumValues/not", this.lang, "否")
                    },
                    {
                        "value": "is",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f7e1726e-00e4-4cc4-bdbf-b2b39384a880/control/enumValues/is", this.lang, "是")
                    }]
            }
        },
        {
            "id": "64d8f353-163f-4904-a55f-09570a21a757",
            "labelCode": "SLCRKMXID",
            "code": "SLCRKMXID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/64d8f353-163f-4904-a55f-09570a21a757", this.lang, "申领出入库明细ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/64d8f353-163f-4904-a55f-09570a21a757/placeHolder", this.lang, ""),
            "control": {"id":"64d8f353-163f-4904-a55f-09570a21a757","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "c29d130e-ed6c-4122-88b8-edccfe4f228f",
            "labelCode": "MomDocumentCode",
            "code": "MomDocumentCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c29d130e-ed6c-4122-88b8-edccfe4f228f", this.lang, "单据编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c29d130e-ed6c-4122-88b8-edccfe4f228f/placeHolder", this.lang, ""),
            "control": {"id":"c29d130e-ed6c-4122-88b8-edccfe4f228f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e64eb5cd-cec7-44cf-ab6f-b1f56fe19491",
            "labelCode": "MomDocumentTime",
            "code": "MomDocumentTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e64eb5cd-cec7-44cf-ab6f-b1f56fe19491", this.lang, "单据时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e64eb5cd-cec7-44cf-ab6f-b1f56fe19491/placeHolder", this.lang, ""),
            "control": {"id":"e64eb5cd-cec7-44cf-ab6f-b1f56fe19491","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDocumentTime","endFieldCode":"MomDocumentTime"}
        },
        {
            "id": "9b97ac87-83f4-425d-8371-885e241103c4",
            "labelCode": "MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9b97ac87-83f4-425d-8371-885e241103c4", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9b97ac87-83f4-425d-8371-885e241103c4/placeHolder", this.lang, ""),
            "control": {"id":"9b97ac87-83f4-425d-8371-885e241103c4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a1a50c36-b741-49a7-b7b2-5968081a3607",
            "labelCode": "MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a1a50c36-b741-49a7-b7b2-5968081a3607", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a1a50c36-b741-49a7-b7b2-5968081a3607/placeHolder", this.lang, ""),
            "control": {"id":"a1a50c36-b741-49a7-b7b2-5968081a3607","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3a575126-1961-442e-9b5b-b79298a86c34",
            "labelCode": "MomMark",
            "code": "MomMark",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3a575126-1961-442e-9b5b-b79298a86c34", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3a575126-1961-442e-9b5b-b79298a86c34/placeHolder", this.lang, ""),
            "control": {"id":"3a575126-1961-442e-9b5b-b79298a86c34","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a42e5cbc-6251-4bb8-954c-468905e8cbf8",
            "labelCode": "MomSpecifications",
            "code": "MomSpecifications",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a42e5cbc-6251-4bb8-954c-468905e8cbf8", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a42e5cbc-6251-4bb8-954c-468905e8cbf8/placeHolder", this.lang, ""),
            "control": {"id":"a42e5cbc-6251-4bb8-954c-468905e8cbf8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bcd66eae-5faf-42c0-ab0a-8bd30b0bd199",
            "labelCode": "MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bcd66eae-5faf-42c0-ab0a-8bd30b0bd199", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bcd66eae-5faf-42c0-ab0a-8bd30b0bd199/placeHolder", this.lang, ""),
            "control": {"id":"bcd66eae-5faf-42c0-ab0a-8bd30b0bd199","controltype":"text","require":false,"className":""}
        },
        {
            "id": "27c2d0e8-817e-4675-a3b5-79c8c395e8f2",
            "labelCode": "MomWarehouse",
            "code": "MomWarehouse",
            "name": this.langService.transform("QueryScheme/query-scheme-1/27c2d0e8-817e-4675-a3b5-79c8c395e8f2", this.lang, "仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/27c2d0e8-817e-4675-a3b5-79c8c395e8f2/placeHolder", this.lang, ""),
            "control": {"id":"27c2d0e8-817e-4675-a3b5-79c8c395e8f2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9c5fb0df-077d-4162-89b5-9afa23e9a6a5",
            "labelCode": "MomHandledBy",
            "code": "MomHandledBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9c5fb0df-077d-4162-89b5-9afa23e9a6a5", this.lang, "经手人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9c5fb0df-077d-4162-89b5-9afa23e9a6a5/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "QTRKVO.momHandledBy",
                "textField": "name",
                "valueField": "name",
                "idField": "id",
                "helpId": "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        },
        {
            "id": "7ccfd50b-dffa-42ee-8752-ad2521720eb5",
            "labelCode": "MomDocumentStatus",
            "code": "MomDocumentStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5", this.lang, "单据状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "0",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/control/enumValues/0", this.lang, "存草稿")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/control/enumValues/1", this.lang, "已完成")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/7ccfd50b-dffa-42ee-8752-ad2521720eb5/control/enumValues/2", this.lang, "已红冲")
                    }]
            }
        }]
                
                
}