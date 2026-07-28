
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
import { DGMOMGLSYMGJGZJYHHBRepository } from '../../models/dgmomglsymgjgzjyhhbrepository';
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
import { rootviewmodelsubmitWithBizDefKey1Handler } from '../../viewmodels/handlers/rootviewmodelsubmitwithbizdefkey1handler';
import { rootViewProcess1Handler } from '../../viewmodels/handlers/rootviewprocess1handler';
import { DGMOMGLSYMGJGZJYHHBProxy } from '../../models/dgmomglsymgjgzjyhhbproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMGJGZJYHHBRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '73bca4fb-768d-4451-9142-586b9fedc84b' },
        DGMOMGLSYMGJGZJYHHBProxy,
        DGMOMGLSYMGJGZJYHHBRepository,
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
        { provide: FORM_ID, useValue: "c45da7ac-a778-4801-af89-b55641df5d49" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelsubmitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootViewProcess1Handler, multi: true },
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
        this.viewModel.Filter1(); 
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
        "id": "toolBarItem-o32j",
        "text": this.langService.transform("toolBarItem-o32j", this.lang, "提交审批"),
        "resourceId": "toolBarItem-o32j",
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
        'toolBarItem-o32j': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': true,
        'button-delete': true,
        'toolBarItem-o32j': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.Remove1(args);
                break;
            case 'toolBarItem-o32j': 
                this.viewModel.rootviewmodelsubmitWithBizDefKey1(args);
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
            "id": "4a8ec305-1e5c-4ceb-9a46-0421cf820048",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4a8ec305-1e5c-4ceb-9a46-0421cf820048", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4a8ec305-1e5c-4ceb-9a46-0421cf820048/placeHolder", this.lang, ""),
            "control": {"id":"4a8ec305-1e5c-4ceb-9a46-0421cf820048","controltype":"text","require":false,"className":""}
        },
        {
            "id": "248b592e-ec6b-49d2-abd6-8cee3fb8cf80",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/248b592e-ec6b-49d2-abd6-8cee3fb8cf80", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/248b592e-ec6b-49d2-abd6-8cee3fb8cf80/placeHolder", this.lang, ""),
            "control": {"id":"248b592e-ec6b-49d2-abd6-8cee3fb8cf80","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "82c41195-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/82c41195-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/82c41195-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"82c41195-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "82c41195-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/82c41195-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/82c41195-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"82c41195-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "82c41195-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/82c41195-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/82c41195-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"82c41195-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "82c41195-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/82c41195-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/82c41195-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"82c41195-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "ea918fb3-18ca-4523-8543-22f84a43dd85",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85", this.lang, "数据状态（0：有效 1：无效）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "idField": "value",
                "textField": "name",
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/ea918fb3-18ca-4523-8543-22f84a43dd85/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "0e92cf01-c1d2-4ae2-a663-9d4639c9024c",
            "labelCode": "ParentID",
            "code": "ParentID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0e92cf01-c1d2-4ae2-a663-9d4639c9024c", this.lang, "出入库明细表ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0e92cf01-c1d2-4ae2-a663-9d4639c9024c/placeHolder", this.lang, ""),
            "control": {"id":"0e92cf01-c1d2-4ae2-a663-9d4639c9024c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3fd006b7-258e-466a-bee4-47c4543c72ba",
            "labelCode": "MomReplaceReturnState",
            "code": "MomReplaceReturnState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba", this.lang, "更换还回状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/0", this.lang, "更换")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/1", this.lang, "归还")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/2", this.lang, "报废")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3fd006b7-258e-466a-bee4-47c4543c72ba/control/enumValues/3", this.lang, "续借")
                    }]
            }
        },
        {
            "id": "09f82e37-6f3f-464c-89b1-d2f211877d9c",
            "labelCode": "MomGJKCIdGH",
            "code": "MomGJKCIdGH",
            "name": this.langService.transform("QueryScheme/query-scheme-1/09f82e37-6f3f-464c-89b1-d2f211877d9c", this.lang, "更换的库存ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/09f82e37-6f3f-464c-89b1-d2f211877d9c/placeHolder", this.lang, ""),
            "control": {"id":"09f82e37-6f3f-464c-89b1-d2f211877d9c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "59d50d7e-03f1-4b3c-b206-e3c3a54a8704",
            "labelCode": "MomToolinaId.MomToolinaId",
            "code": "MomToolinaId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/59d50d7e-03f1-4b3c-b206-e3c3a54a8704", this.lang, "更换的工具ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/59d50d7e-03f1-4b3c-b206-e3c3a54a8704/placeHolder", this.lang, ""),
            "control": {"id":"59d50d7e-03f1-4b3c-b206-e3c3a54a8704","controltype":"text","require":false,"className":""}
        },
        {
            "id": "45c5bd46-76ba-4464-962b-8a1b0a1d3f9b",
            "labelCode": "MomToolinaId.MomToolinaId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/45c5bd46-76ba-4464-962b-8a1b0a1d3f9b", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/45c5bd46-76ba-4464-962b-8a1b0a1d3f9b/placeHolder", this.lang, ""),
            "control": {"id":"45c5bd46-76ba-4464-962b-8a1b0a1d3f9b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3093fbc2-22c9-41bf-8ad4-b446761a1146",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3093fbc2-22c9-41bf-8ad4-b446761a1146", this.lang, "物料编码/图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3093fbc2-22c9-41bf-8ad4-b446761a1146/placeHolder", this.lang, ""),
            "control": {"id":"3093fbc2-22c9-41bf-8ad4-b446761a1146","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b4d17582-d776-4cb3-8ca1-55e2efd1b98b",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b4d17582-d776-4cb3-8ca1-55e2efd1b98b", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b4d17582-d776-4cb3-8ca1-55e2efd1b98b/placeHolder", this.lang, ""),
            "control": {"id":"b4d17582-d776-4cb3-8ca1-55e2efd1b98b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialType",
            "code": "MomMaterialType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f", this.lang, "物料类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f/placeHolder", this.lang, ""),
            "control": {"id":"7c9f0d78-9ea4-4b72-9a9b-9b17e51ee39f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "71b9337a-a9ec-40c9-b384-b6f4f1ce2f44",
            "labelCode": "MomToolinaId.MomToolinaId_MomModelNumber",
            "code": "MomModelNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/71b9337a-a9ec-40c9-b384-b6f4f1ce2f44", this.lang, "型号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/71b9337a-a9ec-40c9-b384-b6f4f1ce2f44/placeHolder", this.lang, ""),
            "control": {"id":"71b9337a-a9ec-40c9-b384-b6f4f1ce2f44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "52717d5b-462c-44a7-a8d5-c4a76965bb24",
            "labelCode": "MomToolinaId.MomToolinaId_MomSpecification",
            "code": "MomSpecification",
            "name": this.langService.transform("QueryScheme/query-scheme-1/52717d5b-462c-44a7-a8d5-c4a76965bb24", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/52717d5b-462c-44a7-a8d5-c4a76965bb24/placeHolder", this.lang, ""),
            "control": {"id":"52717d5b-462c-44a7-a8d5-c4a76965bb24","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eba8e0ef-bd7b-4cbb-8b9f-721a999cefba",
            "labelCode": "MomToolinaId.MomToolinaId_MomType",
            "code": "MomType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/eba8e0ef-bd7b-4cbb-8b9f-721a999cefba", this.lang, "分类"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/eba8e0ef-bd7b-4cbb-8b9f-721a999cefba/placeHolder", this.lang, ""),
            "control": {"id":"eba8e0ef-bd7b-4cbb-8b9f-721a999cefba","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b6987169-253d-441f-8021-787d249a2d5d",
            "labelCode": "MomToolinaId.MomToolinaId_MomUnit",
            "code": "MomUnit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b6987169-253d-441f-8021-787d249a2d5d", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b6987169-253d-441f-8021-787d249a2d5d/placeHolder", this.lang, ""),
            "control": {"id":"b6987169-253d-441f-8021-787d249a2d5d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9",
            "labelCode": "MomReplacementTime",
            "code": "MomReplacementTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9", this.lang, "更换时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9/placeHolder", this.lang, ""),
            "control": {"id":"48aa2594-8f36-45d1-9a8c-7ab3ab04ffc9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomReplacementTime","endFieldCode":"MomReplacementTime"}
        },
        {
            "id": "d8d45e25-6115-42fd-afbb-8e4cda379729",
            "labelCode": "MomReplacement",
            "code": "MomReplacement",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d8d45e25-6115-42fd-afbb-8e4cda379729", this.lang, "更换人（库管）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d8d45e25-6115-42fd-afbb-8e4cda379729/placeHolder", this.lang, ""),
            "control": {"id":"d8d45e25-6115-42fd-afbb-8e4cda379729","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a90e9630-6444-4614-840b-9b64f11bdd1d",
            "labelCode": "MomReplaceReason",
            "code": "MomReplaceReason",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a90e9630-6444-4614-840b-9b64f11bdd1d", this.lang, "更换原因"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a90e9630-6444-4614-840b-9b64f11bdd1d/placeHolder", this.lang, ""),
            "control": {"id":"a90e9630-6444-4614-840b-9b64f11bdd1d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dae02197-8601-4fc9-af29-26438b683a0e",
            "labelCode": "MomReturnTime",
            "code": "MomReturnTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dae02197-8601-4fc9-af29-26438b683a0e", this.lang, "预计还回时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dae02197-8601-4fc9-af29-26438b683a0e/placeHolder", this.lang, ""),
            "control": {"id":"dae02197-8601-4fc9-af29-26438b683a0e","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomReturnTime","endFieldCode":"MomReturnTime"}
        },
        {
            "id": "4130c9b2-08ad-4b91-ab69-9797a2e4aac6",
            "labelCode": "MomNumber",
            "code": "MomNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4130c9b2-08ad-4b91-ab69-9797a2e4aac6", this.lang, "更换/还回数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4130c9b2-08ad-4b91-ab69-9797a2e4aac6/placeHolder", this.lang, ""),
            "control": {"id":"4130c9b2-08ad-4b91-ab69-9797a2e4aac6","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "c338f269-b643-4fa2-8df7-f286fa875e91",
            "labelCode": "MomRealReturnTime",
            "code": "MomRealReturnTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c338f269-b643-4fa2-8df7-f286fa875e91", this.lang, "实际还回时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c338f269-b643-4fa2-8df7-f286fa875e91/placeHolder", this.lang, ""),
            "control": {"id":"c338f269-b643-4fa2-8df7-f286fa875e91","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomRealReturnTime","endFieldCode":"MomRealReturnTime"}
        },
        {
            "id": "5668c239-b38b-410f-9aea-618346cc234e",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId",
            "code": "MomReservoirAreaId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5668c239-b38b-410f-9aea-618346cc234e", this.lang, "库区ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5668c239-b38b-410f-9aea-618346cc234e/placeHolder", this.lang, ""),
            "control": {"id":"5668c239-b38b-410f-9aea-618346cc234e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "091945c9-4198-48cc-91c4-441ebe102528",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/091945c9-4198-48cc-91c4-441ebe102528", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/091945c9-4198-48cc-91c4-441ebe102528/placeHolder", this.lang, ""),
            "control": {"id":"091945c9-4198-48cc-91c4-441ebe102528","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e97eb2fd-3509-4cde-aa77-d15d31ac98be",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e97eb2fd-3509-4cde-aa77-d15d31ac98be", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e97eb2fd-3509-4cde-aa77-d15d31ac98be/placeHolder", this.lang, ""),
            "control": {"id":"e97eb2fd-3509-4cde-aa77-d15d31ac98be","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a961503e-0cec-42e0-ab32-dacd605691a8",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a961503e-0cec-42e0-ab32-dacd605691a8", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a961503e-0cec-42e0-ab32-dacd605691a8/placeHolder", this.lang, ""),
            "control": {"id":"a961503e-0cec-42e0-ab32-dacd605691a8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "555970de-d781-4608-9e8c-d4abb736a1bc",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/555970de-d781-4608-9e8c-d4abb736a1bc/control/enumValues/3", this.lang, "超期检修存储")
                    }]
            }
        },
        {
            "id": "d0624424-ecac-4fa5-99fd-4bdd300d0a0d",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId",
            "code": "MomGoodSalLocationId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d0624424-ecac-4fa5-99fd-4bdd300d0a0d", this.lang, "货位ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d0624424-ecac-4fa5-99fd-4bdd300d0a0d/placeHolder", this.lang, ""),
            "control": {"id":"d0624424-ecac-4fa5-99fd-4bdd300d0a0d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "69be35cb-159e-471b-a4e4-d422086d9b3c",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/69be35cb-159e-471b-a4e4-d422086d9b3c", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/69be35cb-159e-471b-a4e4-d422086d9b3c/placeHolder", this.lang, ""),
            "control": {"id":"69be35cb-159e-471b-a4e4-d422086d9b3c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6c922d18-e744-4c9b-9dbb-2afaff55f76f",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6c922d18-e744-4c9b-9dbb-2afaff55f76f", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6c922d18-e744-4c9b-9dbb-2afaff55f76f/placeHolder", this.lang, ""),
            "control": {"id":"6c922d18-e744-4c9b-9dbb-2afaff55f76f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d8486be5-57fb-4c17-ab3a-759682f0cf1f",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d8486be5-57fb-4c17-ab3a-759682f0cf1f", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d8486be5-57fb-4c17-ab3a-759682f0cf1f/placeHolder", this.lang, ""),
            "control": {"id":"d8486be5-57fb-4c17-ab3a-759682f0cf1f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_MomReservoirAreaMessage",
            "code": "MomReservoirAreaMessage",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2", this.lang, "库区信息"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2/placeHolder", this.lang, ""),
            "control": {"id":"0af50c48-ab7f-4f9b-8f25-4bfbf7860fa2","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "0e92cf01-c1d2-4ae2-a663-9d4639c9024c",
            "labelCode": "ParentID",
            "code": "ParentID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0e92cf01-c1d2-4ae2-a663-9d4639c9024c", this.lang, "出入库明细表ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0e92cf01-c1d2-4ae2-a663-9d4639c9024c/placeHolder", this.lang, ""),
            "control": {"id":"0e92cf01-c1d2-4ae2-a663-9d4639c9024c","controltype":"text","require":false,"className":""}
        }]
                
                
}