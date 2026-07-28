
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
        { provide: FORM_METADATA_ID_TOKEN, useValue: '3dd966c7-baf9-4403-b27e-88b720b8cc0d' },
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
        { provide: FORM_ID, useValue: "13246520-c82b-4a84-b964-0ac6536147b8" },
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
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-view': true,
        'button-delete': true,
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
            "id": "83695755-857f-4699-b6c2-fcbbeb954b9b",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/83695755-857f-4699-b6c2-fcbbeb954b9b", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/83695755-857f-4699-b6c2-fcbbeb954b9b/placeHolder", this.lang, ""),
            "control": {"id":"83695755-857f-4699-b6c2-fcbbeb954b9b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3b8275cf-8101-45f5-b64e-8014425c9b11",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3b8275cf-8101-45f5-b64e-8014425c9b11", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3b8275cf-8101-45f5-b64e-8014425c9b11/placeHolder", this.lang, ""),
            "control": {"id":"3b8275cf-8101-45f5-b64e-8014425c9b11","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"452d7a6f-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "452d7a6f-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"452d7a6f-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "452d7a6f-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"452d7a6f-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "452d7a6f-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/452d7a6f-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"452d7a6f-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "282242a9-5095-4e32-b674-7d304461c101",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101", this.lang, "数据状态（0：有效 1：无效）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/282242a9-5095-4e32-b674-7d304461c101/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "d7b56249-0406-440d-a1d6-6fadefc166d2",
            "labelCode": "ParentID",
            "code": "ParentID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d7b56249-0406-440d-a1d6-6fadefc166d2", this.lang, "出入库明细表ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d7b56249-0406-440d-a1d6-6fadefc166d2/placeHolder", this.lang, ""),
            "control": {"id":"d7b56249-0406-440d-a1d6-6fadefc166d2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "68fe6892-8e57-42ae-ad97-db67b029cc18",
            "labelCode": "MomReplaceReturnState",
            "code": "MomReplaceReturnState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18", this.lang, "更换还回状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/control/enumValues/0", this.lang, "更换")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/control/enumValues/1", this.lang, "归还")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/68fe6892-8e57-42ae-ad97-db67b029cc18/control/enumValues/2", this.lang, "报废")
                    }]
            }
        },
        {
            "id": "d443b265-90e6-443d-9476-6a9c497b3a5b",
            "labelCode": "MomGJKCIdGH",
            "code": "MomGJKCIdGH",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d443b265-90e6-443d-9476-6a9c497b3a5b", this.lang, "更换的库存ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d443b265-90e6-443d-9476-6a9c497b3a5b/placeHolder", this.lang, ""),
            "control": {"id":"d443b265-90e6-443d-9476-6a9c497b3a5b","controltype":"text","require":false,"className":""}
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
            "id": "5e1142ae-52df-42f7-b79a-3b20dc0c5269",
            "labelCode": "MomToolinaId.MomToolinaId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5e1142ae-52df-42f7-b79a-3b20dc0c5269", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5e1142ae-52df-42f7-b79a-3b20dc0c5269/placeHolder", this.lang, ""),
            "control": {"id":"5e1142ae-52df-42f7-b79a-3b20dc0c5269","controltype":"text","require":false,"className":""}
        },
        {
            "id": "818670c2-4659-4efd-ba73-7579e2868dd9",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/818670c2-4659-4efd-ba73-7579e2868dd9", this.lang, "物料编码/图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/818670c2-4659-4efd-ba73-7579e2868dd9/placeHolder", this.lang, ""),
            "control": {"id":"818670c2-4659-4efd-ba73-7579e2868dd9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/acd08c61-48d4-4c08-b32f-6ce3dccfeaef", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/acd08c61-48d4-4c08-b32f-6ce3dccfeaef/placeHolder", this.lang, ""),
            "control": {"id":"acd08c61-48d4-4c08-b32f-6ce3dccfeaef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4109cd00-528c-424d-b2bc-f1155306e19d",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialType",
            "code": "MomMaterialType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4109cd00-528c-424d-b2bc-f1155306e19d", this.lang, "物料类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4109cd00-528c-424d-b2bc-f1155306e19d/placeHolder", this.lang, ""),
            "control": {"id":"4109cd00-528c-424d-b2bc-f1155306e19d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "16f49e07-0636-4bd6-8ebd-a1e4492575fc",
            "labelCode": "MomToolinaId.MomToolinaId_MomModelNumber",
            "code": "MomModelNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/16f49e07-0636-4bd6-8ebd-a1e4492575fc", this.lang, "型号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/16f49e07-0636-4bd6-8ebd-a1e4492575fc/placeHolder", this.lang, ""),
            "control": {"id":"16f49e07-0636-4bd6-8ebd-a1e4492575fc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ef05ba3b-6e7f-4de8-a777-81e9b51a13ba",
            "labelCode": "MomToolinaId.MomToolinaId_MomSpecification",
            "code": "MomSpecification",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ef05ba3b-6e7f-4de8-a777-81e9b51a13ba", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ef05ba3b-6e7f-4de8-a777-81e9b51a13ba/placeHolder", this.lang, ""),
            "control": {"id":"ef05ba3b-6e7f-4de8-a777-81e9b51a13ba","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1c4c6ead-46cc-4a30-9469-4988220dbf16",
            "labelCode": "MomToolinaId.MomToolinaId_MomType",
            "code": "MomType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1c4c6ead-46cc-4a30-9469-4988220dbf16", this.lang, "分类"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1c4c6ead-46cc-4a30-9469-4988220dbf16/placeHolder", this.lang, ""),
            "control": {"id":"1c4c6ead-46cc-4a30-9469-4988220dbf16","controltype":"text","require":false,"className":""}
        },
        {
            "id": "14529932-4176-4e9d-8207-d9aa195a5388",
            "labelCode": "MomToolinaId.MomToolinaId_MomUnit",
            "code": "MomUnit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/14529932-4176-4e9d-8207-d9aa195a5388", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/14529932-4176-4e9d-8207-d9aa195a5388/placeHolder", this.lang, ""),
            "control": {"id":"14529932-4176-4e9d-8207-d9aa195a5388","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d0011838-b87f-4cdd-a1d4-5a7da8edae0c",
            "labelCode": "MomReplacementTime",
            "code": "MomReplacementTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d0011838-b87f-4cdd-a1d4-5a7da8edae0c", this.lang, "更换时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d0011838-b87f-4cdd-a1d4-5a7da8edae0c/placeHolder", this.lang, ""),
            "control": {"id":"d0011838-b87f-4cdd-a1d4-5a7da8edae0c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomReplacementTime","endFieldCode":"MomReplacementTime"}
        },
        {
            "id": "94e47059-ed51-4bca-a5b6-019d6584fd05",
            "labelCode": "MomReplacement",
            "code": "MomReplacement",
            "name": this.langService.transform("QueryScheme/query-scheme-1/94e47059-ed51-4bca-a5b6-019d6584fd05", this.lang, "更换人（库管）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/94e47059-ed51-4bca-a5b6-019d6584fd05/placeHolder", this.lang, ""),
            "control": {"id":"94e47059-ed51-4bca-a5b6-019d6584fd05","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c",
            "labelCode": "MomReplaceReason",
            "code": "MomReplaceReason",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c", this.lang, "更换原因"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c/placeHolder", this.lang, ""),
            "control": {"id":"3c6d6a8a-c485-4709-a4fd-dc48f8c49a1c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "50dd3d72-117d-450d-b73b-0b1de08461f4",
            "labelCode": "MomReturnTime",
            "code": "MomReturnTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/50dd3d72-117d-450d-b73b-0b1de08461f4", this.lang, "预计还回时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/50dd3d72-117d-450d-b73b-0b1de08461f4/placeHolder", this.lang, ""),
            "control": {"id":"50dd3d72-117d-450d-b73b-0b1de08461f4","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomReturnTime","endFieldCode":"MomReturnTime"}
        },
        {
            "id": "e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1",
            "labelCode": "MomNumber",
            "code": "MomNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1", this.lang, "更换/还回数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1/placeHolder", this.lang, ""),
            "control": {"id":"e4fd2d38-dab0-4d7a-8555-2cf9b40fbfe1","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "168b656a-056f-46ef-9b6c-ac9e2ca3b187",
            "labelCode": "MomRealReturnTime",
            "code": "MomRealReturnTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/168b656a-056f-46ef-9b6c-ac9e2ca3b187", this.lang, "实际还回时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/168b656a-056f-46ef-9b6c-ac9e2ca3b187/placeHolder", this.lang, ""),
            "control": {"id":"168b656a-056f-46ef-9b6c-ac9e2ca3b187","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomRealReturnTime","endFieldCode":"MomRealReturnTime"}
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
            "id": "bb87afc9-ecd9-4a9a-93df-15bd2310c0f1",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bb87afc9-ecd9-4a9a-93df-15bd2310c0f1", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bb87afc9-ecd9-4a9a-93df-15bd2310c0f1/placeHolder", this.lang, ""),
            "control": {"id":"bb87afc9-ecd9-4a9a-93df-15bd2310c0f1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bdd0bd12-34ba-487c-ad79-b169fcdd81b1",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bdd0bd12-34ba-487c-ad79-b169fcdd81b1", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bdd0bd12-34ba-487c-ad79-b169fcdd81b1/placeHolder", this.lang, ""),
            "control": {"id":"bdd0bd12-34ba-487c-ad79-b169fcdd81b1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "42a8e00e-5011-4d61-a86f-c8daed581f96",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/42a8e00e-5011-4d61-a86f-c8daed581f96", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/42a8e00e-5011-4d61-a86f-c8daed581f96/placeHolder", this.lang, ""),
            "control": {"id":"42a8e00e-5011-4d61-a86f-c8daed581f96","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/3", this.lang, "超期检修存储")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b97fe9f-4491-4e3d-92f8-e63dd1bc5bc5/control/enumValues/4", this.lang, "报废存储")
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
            "id": "ce75d768-458f-4f91-a4f4-c438eaad0574",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ce75d768-458f-4f91-a4f4-c438eaad0574", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ce75d768-458f-4f91-a4f4-c438eaad0574/placeHolder", this.lang, ""),
            "control": {"id":"ce75d768-458f-4f91-a4f4-c438eaad0574","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c32e143f-55c7-41d4-b577-3990068943fd",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c32e143f-55c7-41d4-b577-3990068943fd", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c32e143f-55c7-41d4-b577-3990068943fd/placeHolder", this.lang, ""),
            "control": {"id":"c32e143f-55c7-41d4-b577-3990068943fd","controltype":"text","require":false,"className":""}
        },
        {
            "id": "044c4868-952a-4d41-943f-607a33b0aec6",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/044c4868-952a-4d41-943f-607a33b0aec6", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/044c4868-952a-4d41-943f-607a33b0aec6/placeHolder", this.lang, ""),
            "control": {"id":"044c4868-952a-4d41-943f-607a33b0aec6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ce701753-2bdd-4ac2-8824-6abf69787fce",
            "labelCode": "MomGoodSalLocationId.MomGoodSalLocationId_MomReservoirAreaMessage",
            "code": "MomReservoirAreaMessage",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ce701753-2bdd-4ac2-8824-6abf69787fce", this.lang, "库区信息"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ce701753-2bdd-4ac2-8824-6abf69787fce/placeHolder", this.lang, ""),
            "control": {"id":"ce701753-2bdd-4ac2-8824-6abf69787fce","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9f23b5cb-d26d-4625-9265-613791f2b9d4",
            "labelCode": "MomPassOrNotPass",
            "code": "MomPassOrNotPass",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9f23b5cb-d26d-4625-9265-613791f2b9d4", this.lang, "是否通过（0：通过 1：不通过）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9f23b5cb-d26d-4625-9265-613791f2b9d4/placeHolder", this.lang, ""),
            "control": {"id":"9f23b5cb-d26d-4625-9265-613791f2b9d4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1bf7b5aa-6932-4cc7-83c3-57165041c611",
            "labelCode": "MomWorkShopId",
            "code": "MomWorkShopId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1bf7b5aa-6932-4cc7-83c3-57165041c611", this.lang, "所属车间ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1bf7b5aa-6932-4cc7-83c3-57165041c611/placeHolder", this.lang, ""),
            "control": {"id":"1bf7b5aa-6932-4cc7-83c3-57165041c611","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
            "labelCode": "MomProcessType",
            "code": "MomProcessType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1934aedb-ea5f-4a1e-88a7-e79d26333c82", this.lang, "处理类型（0：报废 1：维修）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1934aedb-ea5f-4a1e-88a7-e79d26333c82/placeHolder", this.lang, ""),
            "control": {"id":"1934aedb-ea5f-4a1e-88a7-e79d26333c82","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a24759a8-a76c-489a-b943-99bb4efbcc48",
            "labelCode": "MomProcessState",
            "code": "MomProcessState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48", this.lang, "处理状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/control/enumValues/0", this.lang, "待处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/control/enumValues/1", this.lang, "已处理")
                    }]
            }
        },
        {
            "id": "07b8617c-3507-4443-ba4f-59230b6ecad2",
            "labelCode": "MomProcessUser.MomProcessUser",
            "code": "MomProcessUser",
            "name": this.langService.transform("QueryScheme/query-scheme-1/07b8617c-3507-4443-ba4f-59230b6ecad2", this.lang, "处理人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/07b8617c-3507-4443-ba4f-59230b6ecad2/placeHolder", this.lang, ""),
            "control": {"id":"07b8617c-3507-4443-ba4f-59230b6ecad2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4ee2122b-156e-43ed-9946-5317592680aa",
            "labelCode": "MomProcessUser.MomProcessUser_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4ee2122b-156e-43ed-9946-5317592680aa", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4ee2122b-156e-43ed-9946-5317592680aa/placeHolder", this.lang, ""),
            "control": {"id":"4ee2122b-156e-43ed-9946-5317592680aa","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b2a4eb57-8e79-4e36-b32f-a9ef3c114e84",
            "labelCode": "MomProcessUser.MomProcessUser_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b2a4eb57-8e79-4e36-b32f-a9ef3c114e84", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b2a4eb57-8e79-4e36-b32f-a9ef3c114e84/placeHolder", this.lang, ""),
            "control": {"id":"b2a4eb57-8e79-4e36-b32f-a9ef3c114e84","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
            "labelCode": "MomProcessUser.MomProcessUser_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5fdf273d-bd77-4dfd-b378-d7134fd10a4b", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5fdf273d-bd77-4dfd-b378-d7134fd10a4b/placeHolder", this.lang, ""),
            "control": {"id":"5fdf273d-bd77-4dfd-b378-d7134fd10a4b","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "5fdf273d-bd77-4dfd-b378-d7134fd10a4b",
            "labelCode": "MomProcessUser.MomProcessUser_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5fdf273d-bd77-4dfd-b378-d7134fd10a4b", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5fdf273d-bd77-4dfd-b378-d7134fd10a4b/placeHolder", this.lang, ""),
            "control": {"id":"5fdf273d-bd77-4dfd-b378-d7134fd10a4b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a24759a8-a76c-489a-b943-99bb4efbcc48",
            "labelCode": "MomProcessState",
            "code": "MomProcessState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48", this.lang, "处理状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/control/enumValues/0", this.lang, "待处理")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a24759a8-a76c-489a-b943-99bb4efbcc48/control/enumValues/1", this.lang, "已处理")
                    }]
            }
        },
        {
            "id": "1934aedb-ea5f-4a1e-88a7-e79d26333c82",
            "labelCode": "MomProcessType",
            "code": "MomProcessType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1934aedb-ea5f-4a1e-88a7-e79d26333c82", this.lang, "处理类型（0：报废 1：维修）"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1934aedb-ea5f-4a1e-88a7-e79d26333c82/placeHolder", this.lang, ""),
            "control": {"id":"1934aedb-ea5f-4a1e-88a7-e79d26333c82","controltype":"text","require":false,"className":""}
        },
        {
            "id": "818670c2-4659-4efd-ba73-7579e2868dd9",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialCode",
            "code": "MomMaterialCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/818670c2-4659-4efd-ba73-7579e2868dd9", this.lang, "物料编码/图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/818670c2-4659-4efd-ba73-7579e2868dd9/placeHolder", this.lang, ""),
            "control": {"id":"818670c2-4659-4efd-ba73-7579e2868dd9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "acd08c61-48d4-4c08-b32f-6ce3dccfeaef",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialName",
            "code": "MomMaterialName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/acd08c61-48d4-4c08-b32f-6ce3dccfeaef", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/acd08c61-48d4-4c08-b32f-6ce3dccfeaef/placeHolder", this.lang, ""),
            "control": {"id":"acd08c61-48d4-4c08-b32f-6ce3dccfeaef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4109cd00-528c-424d-b2bc-f1155306e19d",
            "labelCode": "MomToolinaId.MomToolinaId_MomMaterialType",
            "code": "MomMaterialType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4109cd00-528c-424d-b2bc-f1155306e19d", this.lang, "物料类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4109cd00-528c-424d-b2bc-f1155306e19d/placeHolder", this.lang, ""),
            "control": {"id":"4109cd00-528c-424d-b2bc-f1155306e19d","controltype":"text","require":false,"className":""}
        }]
                
                
}