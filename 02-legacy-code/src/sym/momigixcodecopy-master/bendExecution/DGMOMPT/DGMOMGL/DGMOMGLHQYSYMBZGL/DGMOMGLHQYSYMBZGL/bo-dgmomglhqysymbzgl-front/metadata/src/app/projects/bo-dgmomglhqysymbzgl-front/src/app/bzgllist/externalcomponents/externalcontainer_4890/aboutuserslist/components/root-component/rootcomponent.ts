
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
import { Externalcontainer4890aboutuserslistEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Externalcontainer4890aboutuserslistRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Externalcontainer4890aboutuserslistAboutUsersRepository } from '../../models/aboutusersrepository';
import { Externalcontainer4890aboutuserslistLangService } from '../../lang/lang-pipe';

import { Externalcontainer4890aboutuserslistRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Externalcontainer4890aboutuserslistRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Externalcontainer4890aboutuserslistRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Externalcontainer4890aboutuserslistLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Externalcontainer4890aboutuserslistSearch1Handler } from '../../viewmodels/handlers/search1handler';
import { Externalcontainer4890aboutuserslistRemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Externalcontainer4890aboutuserslistAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Externalcontainer4890aboutuserslistView1Handler } from '../../viewmodels/handlers/view1handler';
import { Externalcontainer4890aboutuserslistEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Externalcontainer4890aboutuserslistRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Externalcontainer4890aboutuserslistrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Externalcontainer4890aboutuserslistrootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { Externalcontainer4890aboutuserslisttoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Externalcontainer4890aboutuserslistrootToolBarItemClick21Handler } from '../../viewmodels/handlers/roottoolbaritemclick21handler';
import { Externalcontainer4890aboutuserslistrootToolBarItemClick31Handler } from '../../viewmodels/handlers/roottoolbaritemclick31handler';
import { Externalcontainer4890aboutuserslistrootToolBarItemClick32Handler } from '../../viewmodels/handlers/roottoolbaritemclick32handler';
import { AboutUsersListFrmControllerService as AboutUsersListFrmControllerService1 } from '../../services/aboutuserslist_frm_controller';
import { Externalcontainer4890aboutuserslistAboutUsersProxy } from '../../models/aboutusersproxy';

@Component({
    selector: 'app-aboutuserslist0juccomponentaboutuserslistrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'AboutUsersList-0juc-component_aboutuserslist_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Externalcontainer4890aboutuserslistAboutUsersRepository },
        Externalcontainer4890aboutuserslistLangService,
        { provide: NAMESPACE, useValue: 'AboutUsersList-0juc-component_aboutuserslist' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Externalcontainer4890aboutuserslistRootViewmodelForm },
        { provide: StateMachine, useClass: Externalcontainer4890aboutuserslistRootViewmodelStateMachine },
        { provide: UIState, useClass: Externalcontainer4890aboutuserslistRootViewmodelUIState },
        AboutUsersListFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '425a3dfd-069e-4ff8-810c-8ec86af54912' },
        Externalcontainer4890aboutuserslistAboutUsersProxy,
        Externalcontainer4890aboutuserslistAboutUsersRepository,
        { provide: ViewModel, useClass: Externalcontainer4890aboutuserslistRootViewmodel },
        { provide: Declaration, useClass: Externalcontainer4890aboutuserslistEventDeclaration },
        { provide: TranslateToken, useExisting: Externalcontainer4890aboutuserslistLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistSearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistrootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslisttoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistrootToolBarItemClick21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistrootToolBarItemClick31Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer4890aboutuserslistrootToolBarItemClick32Handler, multi: true },
        ]
})
export class Externalcontainer4890aboutuserslistRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Externalcontainer4890aboutuserslistRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Externalcontainer4890aboutuserslistLangService,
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
        this.viewModel.Load1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("externalcontainer_4890_aboutuserslist_button-add", this.lang, "新增"),
        "resourceId": "externalcontainer_4890_aboutuserslist_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("externalcontainer_4890_aboutuserslist_button-edit", this.lang, "编辑"),
        "resourceId": "externalcontainer_4890_aboutuserslist_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("externalcontainer_4890_aboutuserslist_button-view", this.lang, "查看"),
        "resourceId": "externalcontainer_4890_aboutuserslist_button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("externalcontainer_4890_aboutuserslist_button-delete", this.lang, "取消关联"),
        "resourceId": "externalcontainer_4890_aboutuserslist_button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-nt8l",
        "text": this.langService.transform("externalcontainer_4890_aboutuserslist_toolBarItem-nt8l", this.lang, "设置班组长"),
        "resourceId": "externalcontainer_4890_aboutuserslist_toolBarItem-nt8l",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-t277",
        "text": this.langService.transform("externalcontainer_4890_aboutuserslist_toolBarItem-t277", this.lang, "设置作业长"),
        "resourceId": "externalcontainer_4890_aboutuserslist_toolBarItem-t277",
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
        'toolBarItem-nt8l': false,
        'toolBarItem-t277': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': false,
        'button-view': false,
        'button-delete': true,
        'toolBarItem-nt8l': true,
        'toolBarItem-t277': true,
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
                this.viewModel.rootToolBarItemClick32(args);
                this.trigger('cancelclick');
                break;
            case 'toolBarItem-nt8l': 
                this.viewModel.toolBarItemClick(args);
                break;
            case 'toolBarItem-t277': 
                this.viewModel.rootToolBarItemClick21(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };

    @NgSubscription({
        name: 'selectChange',
        token: 'BZGLList-2067264201',
        paramMapCollection: [
            {
                frameId: 'AboutUsersList-0juc-component_aboutuserslist_root-component',
                from: 'mainId',
                to: 'mainId'
            }
        ]
    })
    public selectChange(currentComponent: Externalcontainer4890aboutuserslistRootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}