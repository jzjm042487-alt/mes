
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
import { Modalcontainer6481userconnectcardEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer6481userconnectcardRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer6481userconnectcardGspUserWithOrgNameRepository } from '../../models/gspuserwithorgnamerepository';
import { Modalcontainer6481userconnectcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer6481userconnectcardRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer6481userconnectcardRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer6481userconnectcardRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer6481userconnectcardLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer6481userconnectcardSearch1Handler } from '../../viewmodels/handlers/search1handler';
import { Modalcontainer6481userconnectcardRemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Modalcontainer6481userconnectcardAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer6481userconnectcardView1Handler } from '../../viewmodels/handlers/view1handler';
import { Modalcontainer6481userconnectcardEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer6481userconnectcardRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer6481userconnectcardFilter1Handler } from '../../viewmodels/handlers/filter1handler';
import { Modalcontainer6481userconnectcardrootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { Modalcontainer6481userconnectcardrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer6481userconnectcardrootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { UserConnectCardFrmControllerService as UserConnectCardFrmControllerService1 } from '../../services/userconnectcard_frm_controller';
import { Modalcontainer6481userconnectcardGspUserWithOrgNameProxy } from '../../models/gspuserwithorgnameproxy';

@Component({
    selector: 'app-userconnectcardu97qcomponentuserconnectcardrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'userConnectCard-u97q-component_userconnectcard_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6481userconnectcardGspUserWithOrgNameRepository },
        Modalcontainer6481userconnectcardLangService,
        { provide: NAMESPACE, useValue: 'userConnectCard-u97q-component_userconnectcard' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6481userconnectcardRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer6481userconnectcardRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer6481userconnectcardRootViewmodelUIState },
        UserConnectCardFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '672e9f69-63a8-4bc4-b9be-7bf7dfbf3f59' },
        Modalcontainer6481userconnectcardGspUserWithOrgNameProxy,
        Modalcontainer6481userconnectcardGspUserWithOrgNameRepository,
        { provide: ViewModel, useClass: Modalcontainer6481userconnectcardRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer6481userconnectcardEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer6481userconnectcardLangService },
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

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardSearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardrootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6481userconnectcardrootviewmodelmymethod1Handler, multi: true },
        ]
})
export class Modalcontainer6481userconnectcardRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer6481userconnectcardRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6481userconnectcardLangService,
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
        "text": this.langService.transform("modalcontainer_6481_userconnectcard_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_6481_userconnectcard_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_6481_userconnectcard_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_6481_userconnectcard_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("modalcontainer_6481_userconnectcard_button-view", this.lang, "查看"),
        "resourceId": "modalcontainer_6481_userconnectcard_button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("modalcontainer_6481_userconnectcard_button-delete", this.lang, "删除"),
        "resourceId": "modalcontainer_6481_userconnectcard_button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-tw7d",
        "text": this.langService.transform("modalcontainer_6481_userconnectcard_toolBarItem-tw7d", this.lang, "确认关联"),
        "resourceId": "modalcontainer_6481_userconnectcard_toolBarItem-tw7d",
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
        'toolBarItem-tw7d': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': false,
        'button-view': false,
        'button-delete': false,
        'toolBarItem-tw7d': true,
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
            case 'toolBarItem-tw7d': 
                this.viewModel.rootviewmodelmymethod1(args);
                this.trigger('sureclick');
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
    SectionqueryschemesectionMainTitle = this.langService.transform("modalcontainer_6481_userconnectcard_Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("modalcontainer_6481_userconnectcard_Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("modalcontainer_6481_userconnectcard_query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "61a848ed-978d-4be9-8ecd-427d4a9466e0",
            "labelCode": "code",
            "code": "code",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/61a848ed-978d-4be9-8ecd-427d4a9466e0", this.lang, "编号"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/61a848ed-978d-4be9-8ecd-427d4a9466e0/placeHolder", this.lang, ""),
            "control": {"id":"61a848ed-978d-4be9-8ecd-427d4a9466e0","controltype":"text","require":false}
        },
        {
            "id": "0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80",
            "labelCode": "name",
            "code": "name",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80", this.lang, "名称"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80/placeHolder", this.lang, ""),
            "control": {"id":"0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80","controltype":"text","require":false}
        },
        {
            "id": "b340e4eb-a700-4128-930a-8a1458580b3a",
            "labelCode": "topGroup",
            "code": "topGroup",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/b340e4eb-a700-4128-930a-8a1458580b3a", this.lang, "父分组"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/b340e4eb-a700-4128-930a-8a1458580b3a/placeHolder", this.lang, ""),
            "control": {"id":"b340e4eb-a700-4128-930a-8a1458580b3a","controltype":"text","require":false}
        },
        {
            "id": "36f1ba3b-f477-4da9-9fcd-1a21e6c1635d",
            "labelCode": "curGroup",
            "code": "curGroup",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/36f1ba3b-f477-4da9-9fcd-1a21e6c1635d", this.lang, "当前分组"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/36f1ba3b-f477-4da9-9fcd-1a21e6c1635d/placeHolder", this.lang, ""),
            "control": {"id":"36f1ba3b-f477-4da9-9fcd-1a21e6c1635d","controltype":"text","require":false}
        },
        {
            "id": "db8e5d83-c34a-4d3b-be43-ec68aeda735d",
            "labelCode": "orgName",
            "code": "orgName",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/db8e5d83-c34a-4d3b-be43-ec68aeda735d", this.lang, "组织岗位名称"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/db8e5d83-c34a-4d3b-be43-ec68aeda735d/placeHolder", this.lang, ""),
            "control": {"id":"db8e5d83-c34a-4d3b-be43-ec68aeda735d","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "61a848ed-978d-4be9-8ecd-427d4a9466e0",
            "labelCode": "code",
            "code": "code",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/61a848ed-978d-4be9-8ecd-427d4a9466e0", this.lang, "编号"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/61a848ed-978d-4be9-8ecd-427d4a9466e0/placeHolder", this.lang, ""),
            "control": {"id":"61a848ed-978d-4be9-8ecd-427d4a9466e0","controltype":"text","require":false}
        },
        {
            "id": "0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80",
            "labelCode": "name",
            "code": "name",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80", this.lang, "名称"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80/placeHolder", this.lang, ""),
            "control": {"id":"0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80","controltype":"text","require":false}
        },
        {
            "id": "36f1ba3b-f477-4da9-9fcd-1a21e6c1635d",
            "labelCode": "curGroup",
            "code": "curGroup",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/36f1ba3b-f477-4da9-9fcd-1a21e6c1635d", this.lang, "当前分组"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/36f1ba3b-f477-4da9-9fcd-1a21e6c1635d/placeHolder", this.lang, ""),
            "control": {"id":"36f1ba3b-f477-4da9-9fcd-1a21e6c1635d","controltype":"text","require":false}
        },
        {
            "id": "db8e5d83-c34a-4d3b-be43-ec68aeda735d",
            "labelCode": "orgName",
            "code": "orgName",
            "name": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/db8e5d83-c34a-4d3b-be43-ec68aeda735d", this.lang, "组织岗位名称"),
            "placeHolder": this.langService.transform("modalcontainer_6481_userconnectcard_QueryScheme/query-scheme-1/db8e5d83-c34a-4d3b-be43-ec68aeda735d/placeHolder", this.lang, ""),
            "control": {"id":"db8e5d83-c34a-4d3b-be43-ec68aeda735d","controltype":"text","require":false}
        }]
                
                
}