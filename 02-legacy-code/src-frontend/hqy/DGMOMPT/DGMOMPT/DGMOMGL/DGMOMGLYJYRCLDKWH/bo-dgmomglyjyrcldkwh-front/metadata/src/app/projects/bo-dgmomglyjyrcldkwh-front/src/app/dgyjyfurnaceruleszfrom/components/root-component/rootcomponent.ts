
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
import { DgYjyFurnaceRulesRepository } from '../../models/dgyjyfurnacerulesrepository';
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
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelselectOpenTk1Handler } from '../../viewmodels/handlers/rootviewmodelselectopentk1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { DgYjyFurnaceRulesZFromFrmControllerService as DgYjyFurnaceRulesZFromFrmControllerService1 } from '../../services/dgyjyfurnaceruleszfrom_frm_controller';
import { DgYjyFurnaceRulesProxy } from '../../models/dgyjyfurnacerulesproxy';
import { Modalcontainer4329dgyjyfurnacerulestfromRootComponent } from '../../externalcomponents/modalcontainer_4329/dgyjyfurnacerulestfrom/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_4329' : Modalcontainer4329dgyjyfurnacerulestfromRootComponent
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
        { provide: Repository, useExisting: DgYjyFurnaceRulesRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DgYjyFurnaceRulesZFromFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '05a84d78-b7f8-46bb-be2e-e3e5db847a0d' },
        DgYjyFurnaceRulesProxy,
        DgYjyFurnaceRulesRepository,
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
        { provide: FORM_ID, useValue: "fee8b35f-c828-432a-8f3a-07d76bb4b4bb" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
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
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelselectOpenTk1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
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
            "id": "7269b7c4-556f-405e-a2d4-c9424e22fd56",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7269b7c4-556f-405e-a2d4-c9424e22fd56", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7269b7c4-556f-405e-a2d4-c9424e22fd56/placeHolder", this.lang, ""),
            "control": {"id":"7269b7c4-556f-405e-a2d4-c9424e22fd56","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "e9fa8f46-62c9-453d-b91c-b4789c335ea9",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e9fa8f46-62c9-453d-b91c-b4789c335ea9", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e9fa8f46-62c9-453d-b91c-b4789c335ea9/placeHolder", this.lang, ""),
            "control": {"id":"e9fa8f46-62c9-453d-b91c-b4789c335ea9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "12ef8a70-e6d0-44c4-af68-cefb9fef8b7e",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/12ef8a70-e6d0-44c4-af68-cefb9fef8b7e", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/12ef8a70-e6d0-44c4-af68-cefb9fef8b7e/placeHolder", this.lang, ""),
            "control": {"id":"12ef8a70-e6d0-44c4-af68-cefb9fef8b7e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "45c9728f-fe91-4650-861c-41822fb8405b",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/45c9728f-fe91-4650-861c-41822fb8405b", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/45c9728f-fe91-4650-861c-41822fb8405b/placeHolder", this.lang, ""),
            "control": {"id":"45c9728f-fe91-4650-861c-41822fb8405b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d1b178ef-8590-4575-916b-ae12b15a07de",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d1b178ef-8590-4575-916b-ae12b15a07de", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d1b178ef-8590-4575-916b-ae12b15a07de/placeHolder", this.lang, ""),
            "control": {"id":"d1b178ef-8590-4575-916b-ae12b15a07de","controltype":"text","require":false,"className":""}
        },
        {
            "id": "47f7b4dd-07d5-4a6c-883c-e425737f3d34",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/47f7b4dd-07d5-4a6c-883c-e425737f3d34", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/47f7b4dd-07d5-4a6c-883c-e425737f3d34/placeHolder", this.lang, ""),
            "control": {"id":"47f7b4dd-07d5-4a6c-883c-e425737f3d34","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dca13074-657d-4c50-b5bd-f79c667786d7",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dca13074-657d-4c50-b5bd-f79c667786d7", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dca13074-657d-4c50-b5bd-f79c667786d7/placeHolder", this.lang, ""),
            "control": {"id":"dca13074-657d-4c50-b5bd-f79c667786d7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a2bb346c-2f5d-408f-a221-b65c7cdf212a",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a2bb346c-2f5d-408f-a221-b65c7cdf212a", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a2bb346c-2f5d-408f-a221-b65c7cdf212a/placeHolder", this.lang, ""),
            "control": {"id":"a2bb346c-2f5d-408f-a221-b65c7cdf212a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3b97bcf8-a21b-485c-97a5-2d92a5b300c2",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3b97bcf8-a21b-485c-97a5-2d92a5b300c2", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3b97bcf8-a21b-485c-97a5-2d92a5b300c2/placeHolder", this.lang, ""),
            "control": {"id":"3b97bcf8-a21b-485c-97a5-2d92a5b300c2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "97de7bc5-d904-43bc-ad8f-f7eae05e100c",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/97de7bc5-d904-43bc-ad8f-f7eae05e100c", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/97de7bc5-d904-43bc-ad8f-f7eae05e100c/placeHolder", this.lang, ""),
            "control": {"id":"97de7bc5-d904-43bc-ad8f-f7eae05e100c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b81228a5-9c09-4077-b4e7-f7b89333a7d1",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b81228a5-9c09-4077-b4e7-f7b89333a7d1", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b81228a5-9c09-4077-b4e7-f7b89333a7d1/placeHolder", this.lang, ""),
            "control": {"id":"b81228a5-9c09-4077-b4e7-f7b89333a7d1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d6235578-4ddd-440f-bbc9-3a44f1d9aec6",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d6235578-4ddd-440f-bbc9-3a44f1d9aec6", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d6235578-4ddd-440f-bbc9-3a44f1d9aec6/placeHolder", this.lang, ""),
            "control": {"id":"d6235578-4ddd-440f-bbc9-3a44f1d9aec6","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "74ea0a7a-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"74ea0a7a-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "74ea0a7a-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"74ea0a7a-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "74ea0a7a-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"74ea0a7a-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f93789a3-c1af-4f4c-b9b6-19ad3b4b4ae3/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "a6185da0-6192-4aa4-972d-64d68a6f0beb",
            "labelCode": "MomHeatNumbePage.MomHeatNumbePage_MomNumberPage",
            "code": "MomNumberPage",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a6185da0-6192-4aa4-972d-64d68a6f0beb", this.lang, "热处理典卡号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a6185da0-6192-4aa4-972d-64d68a6f0beb/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjyFurnaceRules.momHeatNumbePage_MomHeatNumbePage_MomNumberPage",
                "textField": "momNumberPage",
                "valueField": "momNumberPage",
                "idField": "id",
                "helpId": "6defb40a-08f6-4843-8769-8ac84452e8bd",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momHeatNumbePage.momHeatNumbePage','momNumberPage':'momHeatNumbePage.momHeatNumbePage_MomNumberPage'},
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
            "id": "74ea0a7a-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"74ea0a7a-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomCreateEdit.LastChangedOn","endFieldCode":"MomCreateEdit.LastChangedOn"}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "74ea0a7a-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"74ea0a7a-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "74ea0a7a-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/74ea0a7a-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"74ea0a7a-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomCreateEdit.LastChangedOn","endFieldCode":"MomCreateEdit.LastChangedOn"}
        },
        {
            "id": "a6185da0-6192-4aa4-972d-64d68a6f0beb",
            "labelCode": "MomHeatNumbePage.MomHeatNumbePage_MomNumberPage",
            "code": "MomNumberPage",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a6185da0-6192-4aa4-972d-64d68a6f0beb", this.lang, "热处理典卡号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a6185da0-6192-4aa4-972d-64d68a6f0beb/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjyFurnaceRules.momHeatNumbePage_MomHeatNumbePage_MomNumberPage",
                "textField": "momNumberPage",
                "valueField": "momNumberPage",
                "idField": "id",
                "helpId": "6defb40a-08f6-4843-8769-8ac84452e8bd",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "mapFields": {'id':'momHeatNumbePage.momHeatNumbePage','momNumberPage':'momHeatNumbePage.momHeatNumbePage_MomNumberPage'},
                "singleSelect": true,
                "pageSize": 20,
                "pageList": "10,20,30,50",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                }
            }
        }]
                
                

    @NgSubscription({
        name: 'save',
        token: 'DgYjyFurnaceRulesZFrom-DgYjyFurnaceRulesTFrom-572700706',
    })
    public save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}