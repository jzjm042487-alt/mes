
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
import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { RootViewmodel } from '../../viewmodels/rootviewmodel';
import { DGMOMGLHQYXZBZGLRepository } from '../../models/dgmomglhqyxzbzglrepository';
import { LangService } from '../../lang/lang-pipe';

import { RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Add1Handler } from '../../viewmodels/handlers/add1handler';
import { Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Save1Handler } from '../../viewmodels/handlers/save1handler';
import { Cancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Remove1Handler } from '../../viewmodels/handlers/remove1handler';
import { userInfoLookupPickedHandler } from '../../viewmodels/handlers/userinfolookuppickedhandler';
import { rootviewmodelbatchAppendByPathBasedOnHelpSelections1Handler } from '../../viewmodels/handlers/rootviewmodelbatchappendbypathbasedonhelpselections1handler';
import { rootviewmodelopenHiddenHelp1Handler } from '../../viewmodels/handlers/rootviewmodelopenhiddenhelp1handler';
import { userinfoLookupPicking2Handler } from '../../viewmodels/handlers/userinfolookuppicking2handler';
import { rootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { toolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { toolBarItemClick3Handler } from '../../viewmodels/handlers/toolbaritemclick3handler';
import { toolBarItemClick4Handler } from '../../viewmodels/handlers/toolbaritemclick4handler';
import { rootviewmodelSave1Handler } from '../../viewmodels/handlers/rootviewmodelsave1handler';
import { rootviewmodelmysave1Handler } from '../../viewmodels/handlers/rootviewmodelmysave1handler';
import { DGMOMGLHQYBZXZGLListFrmControllerService as DGMOMGLHQYBZXZGLListFrmControllerService1 } from '../../services/dgmomglhqybzxzgllist_frm_controller';
import { DGMOMGLHQYXZBZGLProxy } from '../../models/dgmomglhqyxzbzglproxy';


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
        { provide: Repository, useExisting: DGMOMGLHQYXZBZGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLHQYBZXZGLListFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'bbe14739-10b3-43bb-9b5d-b4b09581db0e' },
        DGMOMGLHQYXZBZGLProxy,
        DGMOMGLHQYXZBZGLRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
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
        { provide: FORM_ID, useValue: "f6e1c6a3-eca2-4a8b-95c9-2da6d17d7294" },
        { provide: BE_SESSION_HANDLING_STRATEGY_TOKEN, useValue: "SeparatedSession" },
        { provide: EXCEPTION_HANDLER, useClass: ExceptionHandler },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Save1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Cancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Remove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: userInfoLookupPickedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelbatchAppendByPathBasedOnHelpSelections1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenHiddenHelp1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: userinfoLookupPicking2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick4Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmysave1Handler, multi: true },
        ]
})
export class RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('helpId')
    helpId: LookupGridComponent;
            
    @ViewChild("DGMOMGLHQYBZXZGLRYList_cp9b_component", { read: ViewContainerRef }) DGMOMGLHQYBZXZGLRYList_cp9b_componentContainer: ViewContainerRef;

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
        private componentManagerService: ComponentManagerService,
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
        System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/dgmomglhqybzxzglrylist/dgmomglhqybzxzglrylist.js?v=" + new Date().getTime()).then(data => {
            if (this.DGMOMGLHQYBZXZGLRYList_cp9b_componentContainer){
                this.DGMOMGLHQYBZXZGLRYList_cp9b_componentContainer.clear();
            }
            // 获取ngModuleFactory
            let ngModuleFactoryName = Object.keys(data)[0];
            const moduleFactory = data[ngModuleFactoryName] as NgModuleFactory<any>;
            const moduleRef = moduleFactory.create(this.injector);
            if (!moduleRef.instance.trans) {
                console.error("请重新部署子表单脚本，该脚本不符合独立加载要求");
                return;
            }
            moduleRef.instance.trans.resolve(null, null).subscribe(() => {
                const entryComponent = moduleRef["_bootstrapComponents"][0];
                const compFactory = moduleRef.componentFactoryResolver.resolveComponentFactory(entryComponent);


                const cmpRef = this.DGMOMGLHQYBZXZGLRYList_cp9b_componentContainer.createComponent<any>(
                    compFactory,
                    null,
                    this.DGMOMGLHQYBZXZGLRYList_cp9b_componentContainer.injector
                );

                const parentEventBus = this.context.eventBus;
                cmpRef.instance.context.eventBus = parentEventBus;
                cmpRef.instance.context.appContext.useIsoluteEventBus = true;
                cmpRef.instance.context.appContext.isoluteEventBus = parentEventBus;

                const ngDeclaration = cmpRef.instance.getDeclaration().getNgPublicEvent();
                if (ngDeclaration) {
                    Object.keys(ngDeclaration).forEach(t => {
                        const declaration = ngDeclaration[t];
                        // 修正引入脚本的事件定义
                        //declaration["name"]
                        //declaration["token"] = "zuhemain0710-child2form0710-7304474346";
                        
                        if (declaration["name"] == "del"){
                            declaration["token"] = "DGMOMGLHQYBZXZGLList-DGMOMGLHQYBZXZGLRYList-6711445662";
                        };
                    });
                    cmpRef.instance.getDeclaration().initWithDeclarations(cmpRef.instance, ngDeclaration);
                }
                
                __decorate([
                    NgSubscription({
                        name: 'onChange',
                        token: 'onChangetoken',
                        paramMapCollection: [
                            {
                                frameId: 'root-component',
                                from: 'mainId',
                                to: 'mainId'
                            },

                        ]
                    }),
                    __metadata("design:type", Function),
                    __metadata("design:paramtypes", [cmpRef.instance, Object]),
                    __metadata("design:returntype", void 0)
                ], cmpRef.instance, "onChange", null);
                const ngSubscription = cmpRef.instance.getSubscription().getNgEvents(cmpRef.instance);
                if (ngSubscription) {
                    Object.keys(ngSubscription).forEach(t => {
                        const subscription = ngSubscription[t];
                        // 修正引入脚本的事件定义
                        
                        if (subscription["name"] == "onChange"){
                            subscription["token"] = "DGMOMGLHQYBZXZGLList-3126738044";
                        };
                    });
                    cmpRef.instance.getSubscription().initWithSubscriptions(cmpRef.instance, ngSubscription);
                }
                
                cmpRef.instance["onChange"] = function(source, args){
                    cmpRef.instance.viewModel.Load1.call(source, args);
                };
            });
        }).catch(function (error) {
            console.error('加载脚本发生错误', error);
        });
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
        this.componentManagerService.appendControl('helpId', this.helpId);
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
    helpIdLookupPicking = (data) => {
        return this.viewModel.userinfoLookupPicking2.call(this, data);
    }; 
    helpIdLookupPicked = (data) => {
        return this.viewModel.userInfoLookupPicked.call(this, data);
    }; 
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
        "id": "button-save",
        "text": this.langService.transform("button-save", this.lang, "保存"),
        "resourceId": "button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("button-cancel", this.lang, "取消"),
        "resourceId": "button-cancel",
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
        "id": "toolBarItem-xlok",
        "text": this.langService.transform("toolBarItem-xlok", this.lang, "关联用户"),
        "resourceId": "toolBarItem-xlok",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-wcpt",
        "text": this.langService.transform("toolBarItem-wcpt", this.lang, "默认小组"),
        "resourceId": "toolBarItem-wcpt",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-rryu",
        "text": this.langService.transform("toolBarItem-rryu", this.lang, "取消默认"),
        "resourceId": "toolBarItem-rryu",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'toolBarItem-xlok': false,
        'toolBarItem-wcpt': false,
        'toolBarItem-rryu': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
        'button-delete': true,
        'toolBarItem-xlok': true,
        'toolBarItem-wcpt': true,
        'toolBarItem-rryu': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.toolBarItemClick2(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-save': 
                this.viewModel.rootviewmodelmysave1(args);
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
                break;
            case 'toolBarItem-xlok': 
                this.viewModel.toolBarItemClick(args);
                break;
            case 'toolBarItem-wcpt': 
                this.viewModel.toolBarItemClick3(args);
                break;
            case 'toolBarItem-rryu': 
                this.viewModel.toolBarItemClick4(args);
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
    querySchemeContainerRi03 = {
        position: 'inHead',
        contents: [
        ]
    };
    Sectionqueryschemecontainerri03MainTitle = this.langService.transform("Section/query-scheme-container-ri03/mainTitle", this.lang, "");
    Sectionqueryschemecontainerri03SubTitle = this.langService.transform("Section/query-scheme-container-ri03/subTitle", this.lang, "");
    filterTextqueryschemeri03 = this.langService.transform("QueryScheme/query-scheme-ri03/filterText", this.lang, "");
    QuerySolutionqueryschemeri03 = this.langService.transform("query-scheme-ri03", this.lang, "默认筛选方案"); 
    fieldConfigsqueryschemeri03 = [
        {
            "id": "783f721d-2603-484c-a367-af5a59dbfac1",
            "labelCode": "MomTeamGroupId.MomTeamGroupId_MomTeamName",
            "code": "MomTeamName",
            "name": this.langService.transform("QueryScheme/query-scheme-ri03/783f721d-2603-484c-a367-af5a59dbfac1", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-ri03/783f721d-2603-484c-a367-af5a59dbfac1/placeHolder", this.lang, ""),
            "control": {"id":"783f721d-2603-484c-a367-af5a59dbfac1","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
            "labelCode": "MomGroupName",
            "code": "MomGroupName",
            "name": this.langService.transform("QueryScheme/query-scheme-ri03/47b969f7-0d19-47e1-b3d6-60787c10b2a2", this.lang, "小组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-ri03/47b969f7-0d19-47e1-b3d6-60787c10b2a2/placeHolder", this.lang, ""),
            "control": {"id":"47b969f7-0d19-47e1-b3d6-60787c10b2a2","controltype":"text","require":false}
        }]
    presetFieldConfigsqueryschemeri03 = [
        {
            "id": "783f721d-2603-484c-a367-af5a59dbfac1",
            "labelCode": "MomTeamGroupId.MomTeamGroupId_MomTeamName",
            "code": "MomTeamName",
            "name": this.langService.transform("QueryScheme/query-scheme-ri03/783f721d-2603-484c-a367-af5a59dbfac1", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-ri03/783f721d-2603-484c-a367-af5a59dbfac1/placeHolder", this.lang, ""),
            "control": {"id":"783f721d-2603-484c-a367-af5a59dbfac1","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "47b969f7-0d19-47e1-b3d6-60787c10b2a2",
            "labelCode": "MomGroupName",
            "code": "MomGroupName",
            "name": this.langService.transform("QueryScheme/query-scheme-ri03/47b969f7-0d19-47e1-b3d6-60787c10b2a2", this.lang, "小组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-ri03/47b969f7-0d19-47e1-b3d6-60787c10b2a2/placeHolder", this.lang, ""),
            "control": {"id":"47b969f7-0d19-47e1-b3d6-60787c10b2a2","controltype":"text","require":false}
        }]
                
                
    LookupEdithelpIdDialogTitle = this.langService.transform("LookupEdit/helpId/dialogTitle", this.lang, "");
    helpId_PlaceHolder = this.langService.transform("LookupEdit/helpId/placeHolder", this.lang, "");
    helpIdQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
}