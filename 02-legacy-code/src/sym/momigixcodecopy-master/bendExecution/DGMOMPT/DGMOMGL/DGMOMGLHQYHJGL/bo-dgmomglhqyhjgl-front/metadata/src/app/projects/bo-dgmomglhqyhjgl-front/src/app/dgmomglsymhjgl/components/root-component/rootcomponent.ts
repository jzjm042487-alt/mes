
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
import { DGMOMGLSYMHJGLRepository } from '../../models/dgmomglsymhjglrepository';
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
import { toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { toolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelopenDialog4Handler } from '../../viewmodels/handlers/rootviewmodelopendialog4handler';
import { rootviewmodelopenDialog5Handler } from '../../viewmodels/handlers/rootviewmodelopendialog5handler';
import { rootviewmodeltoolBarItemClick21Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick21handler';
import { rootviewmodelmydel1Handler } from '../../viewmodels/handlers/rootviewmodelmydel1handler';
import { toolBarItemClick4Handler } from '../../viewmodels/handlers/toolbaritemclick4handler';
import { rootviewmodeltoolBarItemClick51Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick51handler';
import { rootviewmodeltoolBarItemClick31Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick31handler';
import { rootviewmodeltoolBarItemClickstart1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclickstart1handler';
import { DGMOMGLSYMHJGLFrmControllerService as DGMOMGLSYMHJGLFrmControllerService1 } from '../../services/dgmomglsymhjgl_frm_controller';
import { DGMOMGLSYMHJGLProxy } from '../../models/dgmomglsymhjglproxy';
import { Modalcontainer6733dgmomglsymhjglwhRootComponent } from '../../externalcomponents/modalcontainer_6733/dgmomglsymhjglwh/components/root-component/rootcomponent';
import { Modalcontainer7138startbakingtimeRootComponent } from '../../externalcomponents/modalcontainer_7138/startbakingtime/components/root-component/rootcomponent';
import { Modalcontainer1118endbakintimeRootComponent } from '../../externalcomponents/modalcontainer_1118/endbakintime/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_6733' : Modalcontainer6733dgmomglsymhjglwhRootComponent,
    'modalcontainer_7138' : Modalcontainer7138startbakingtimeRootComponent,
    'modalcontainer_1118' : Modalcontainer1118endbakintimeRootComponent,
    'modalcontainer_5099' : {
        "useIsolateJs": true,
        "modalInstance": modalcontainer_5099
    },
}
export function modalcontainer_5099(options: any, parameter: {
    injector: any, uiState: any, modalService: any, eventBus: any,componentCallback:any,modalInstanceCallback:any,dialogServiceInstance:any
}) {
    const subject = new Subject<any>();
    System.import("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/dgmomglhqyhbjlk/dgmomglhqyhbjlk.js?v=" + new Date().getTime()).then(data => {


        // 获取ngModuleFactory
        let ngModuleFactoryName = Object.keys(data)[0];
        const moduleFactory = data[ngModuleFactoryName] as NgModuleFactory<any>;
        const moduleRef = moduleFactory.create(parameter.injector);
        if (!moduleRef.instance.trans) {
            console.error("请重新编译、部署子表单脚本，该脚本不符合独立加载要求");
            throw new Error("请重新编译、部署子表单脚本，该脚本不符合独立加载要求");
        }
        moduleRef.instance.trans.resolve(null, null).subscribe(() => {
            const entryComponent = moduleRef["_bootstrapComponents"][0];
            const compFactory = moduleRef.componentFactoryResolver.resolveComponentFactory(entryComponent);


            const cmpRef: ComponentRef<any> = compFactory.create(parameter.injector);

            const parentEventBus = parameter.eventBus;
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
                    
                });
                cmpRef.instance.getDeclaration().initWithDeclarations(cmpRef.instance, ngDeclaration);
            }

            

            const ngSubscription = cmpRef.instance.getSubscription().getNgEvents(cmpRef.instance);
            if (ngSubscription) {
                Object.keys(ngSubscription).forEach(t => {
                    const subscription = ngSubscription[t];
                    // 修正引入脚本的事件定义
                    
                });
                cmpRef.instance.getSubscription().initWithSubscriptions(cmpRef.instance, ngSubscription);
            }
            
            if (parameter.componentCallback && typeof parameter.componentCallback === 'function'){
                parameter.componentCallback(cmpRef, { uistate: parameter.uiState });
            }

            let modalRef:any;
            if (parameter.modalInstanceCallback && typeof parameter.modalInstanceCallback==='function'){
                modalRef = parameter.modalInstanceCallback(cmpRef, options, parameter);
                subject.next(modalRef);
            }

        });
    }).catch(function (error) {
        console.error('加载脚本发生错误', error);
        throw new Error("加载脚本发生错误,请尝试重新编译打包该文件" + error);
    });
    return subject;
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
        { provide: Repository, useExisting: DGMOMGLSYMHJGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLSYMHJGLFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'f0b51820-1889-4397-965b-49006b3e9f74' },
        DGMOMGLSYMHJGLProxy,
        DGMOMGLSYMHJGLRepository,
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
        { provide: FORM_ID, useValue: "7d2fc233-a893-46e5-b520-90979354230c" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog4Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog5Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmydel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: toolBarItemClick4Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick51Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick31Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClickstart1Handler, multi: true },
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
        "id": "toolBarItem-ntdo",
        "text": this.langService.transform("toolBarItem-ntdo", this.lang, "烘焙记录"),
        "resourceId": "toolBarItem-ntdo",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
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
        "id": "toolBarItem-4c10",
        "text": this.langService.transform("toolBarItem-4c10", this.lang, "检修"),
        "resourceId": "toolBarItem-4c10",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-i30z",
        "text": this.langService.transform("toolBarItem-i30z", this.lang, "开始烘焙"),
        "resourceId": "toolBarItem-i30z",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-lvi3",
        "text": this.langService.transform("toolBarItem-lvi3", this.lang, "暂停烘焙"),
        "resourceId": "toolBarItem-lvi3",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-yjqq",
        "text": this.langService.transform("toolBarItem-yjqq", this.lang, "继续烘焙"),
        "resourceId": "toolBarItem-yjqq",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-ixam",
        "text": this.langService.transform("toolBarItem-ixam", this.lang, "完成烘焙"),
        "resourceId": "toolBarItem-ixam",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-7zww",
        "text": this.langService.transform("toolBarItem-7zww", this.lang, "换炉"),
        "resourceId": "toolBarItem-7zww",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'toolBarItem-ntdo': false,
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-view': !this.viewModel.stateMachine['canView'],
        'button-delete': !this.viewModel.stateMachine['canRemove'],
        'toolBarItem-4c10': !this.viewModel.stateMachine['Canweixiu'],
        'toolBarItem-i30z': !this.viewModel.stateMachine['Canstarthb'],
        'toolBarItem-lvi3': !this.viewModel.stateMachine['zthb'],
        'toolBarItem-yjqq': !this.viewModel.stateMachine['jxhb'],
        'toolBarItem-ixam': !this.viewModel.stateMachine['CanOverhb'],
        'toolBarItem-7zww': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'toolBarItem-ntdo': true,
        'button-add': true,
        'button-edit': true,
        'button-view': false,
        'button-delete': true,
        'toolBarItem-4c10': true,
        'toolBarItem-i30z': true,
        'toolBarItem-lvi3': true,
        'toolBarItem-yjqq': true,
        'toolBarItem-ixam': true,
        'toolBarItem-7zww': false,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'toolBarItem-ntdo': 
                this.viewModel.rootviewmodelopenDialog3(args);
                break;
            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelopenDialog2(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelmydel1(args);
                break;
            case 'toolBarItem-4c10': 
                this.viewModel.toolBarItemClick(args);
                break;
            case 'toolBarItem-i30z': 
                this.viewModel.rootviewmodeltoolBarItemClickstart1(args);
                break;
            case 'toolBarItem-lvi3': 
                this.viewModel.toolBarItemClick4(args);
                break;
            case 'toolBarItem-yjqq': 
                this.viewModel.rootviewmodeltoolBarItemClick51(args);
                break;
            case 'toolBarItem-ixam': 
                this.viewModel.rootviewmodelopenDialog5(args);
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
            "id": "2099e4b6-4b0b-4989-9d7c-f68553d26d93",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2099e4b6-4b0b-4989-9d7c-f68553d26d93", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2099e4b6-4b0b-4989-9d7c-f68553d26d93/placeHolder", this.lang, ""),
            "control": {"id":"2099e4b6-4b0b-4989-9d7c-f68553d26d93","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "a6c05b97-e9d8-4141-8705-0eb253e0ec00",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a6c05b97-e9d8-4141-8705-0eb253e0ec00", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a6c05b97-e9d8-4141-8705-0eb253e0ec00/placeHolder", this.lang, ""),
            "control": {"id":"a6c05b97-e9d8-4141-8705-0eb253e0ec00","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
            "labelCode": "MomDryingMachineNumber",
            "code": "MomDryingMachineNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fcaaafe9-a9c6-4386-a881-a8348b98e75d", this.lang, "烘机编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fcaaafe9-a9c6-4386-a881-a8348b98e75d/placeHolder", this.lang, ""),
            "control": {"id":"fcaaafe9-a9c6-4386-a881-a8348b98e75d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3166686e-a6e3-46b7-966e-e6d326a4693f",
            "labelCode": "MomDryingMachineName",
            "code": "MomDryingMachineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3166686e-a6e3-46b7-966e-e6d326a4693f", this.lang, "烘机名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3166686e-a6e3-46b7-966e-e6d326a4693f/placeHolder", this.lang, ""),
            "control": {"id":"3166686e-a6e3-46b7-966e-e6d326a4693f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "38374514-2f86-450d-a7c7-34e9e833199c",
            "labelCode": "MomDryingMachineType",
            "code": "MomDryingMachineType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/38374514-2f86-450d-a7c7-34e9e833199c", this.lang, "烘机类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/38374514-2f86-450d-a7c7-34e9e833199c/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/38374514-2f86-450d-a7c7-34e9e833199c/control/enumValues/0", this.lang, "常规")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/38374514-2f86-450d-a7c7-34e9e833199c/control/enumValues/1", this.lang, "核电")
                    }]
            }
        },
        {
            "id": "01db009c-0019-414d-94fe-fdddc2c85f99",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/01db009c-0019-414d-94fe-fdddc2c85f99", this.lang, "所属仓库"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/01db009c-0019-414d-94fe-fdddc2c85f99/placeHolder", this.lang, ""),
            "control": {"id":"01db009c-0019-414d-94fe-fdddc2c85f99","controltype":"text","require":false,"className":""}
        },
        {
            "id": "de971f59-ae63-4f0d-ac6b-daf713250241",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de971f59-ae63-4f0d-ac6b-daf713250241", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de971f59-ae63-4f0d-ac6b-daf713250241/placeHolder", this.lang, ""),
            "control": {"id":"de971f59-ae63-4f0d-ac6b-daf713250241","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5634f98d-75bd-474d-a901-b8421043ebe8",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5634f98d-75bd-474d-a901-b8421043ebe8", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5634f98d-75bd-474d-a901-b8421043ebe8/placeHolder", this.lang, ""),
            "control": {"id":"5634f98d-75bd-474d-a901-b8421043ebe8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "50ac6f6e-ed2d-4bc0-a776-954fcc929fc0",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/50ac6f6e-ed2d-4bc0-a776-954fcc929fc0", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/50ac6f6e-ed2d-4bc0-a776-954fcc929fc0/placeHolder", this.lang, ""),
            "control": {"id":"50ac6f6e-ed2d-4bc0-a776-954fcc929fc0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fe5eb17c-202c-4456-9031-436c261706a6",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead",
            "code": "MomWarehouseHead",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fe5eb17c-202c-4456-9031-436c261706a6", this.lang, "仓库负责人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fe5eb17c-202c-4456-9031-436c261706a6/placeHolder", this.lang, ""),
            "control": {"id":"fe5eb17c-202c-4456-9031-436c261706a6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "97a51942-e2b1-4136-8f15-6eace18bc812",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory",
            "code": "MomAffiliatedFactory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/97a51942-e2b1-4136-8f15-6eace18bc812", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/97a51942-e2b1-4136-8f15-6eace18bc812/placeHolder", this.lang, ""),
            "control": {"id":"97a51942-e2b1-4136-8f15-6eace18bc812","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f7cefb5c-2004-4b38-be54-00804bc5b96a",
            "labelCode": "MomWarehouseId.MomWarehouseId_Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f7cefb5c-2004-4b38-be54-00804bc5b96a", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f7cefb5c-2004-4b38-be54-00804bc5b96a/placeHolder", this.lang, ""),
            "control": {"id":"f7cefb5c-2004-4b38-be54-00804bc5b96a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8890f7c0-65c7-44c0-bfec-7b47d8f52ddf",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_ID",
            "code": "ID(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8890f7c0-65c7-44c0-bfec-7b47d8f52ddf", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8890f7c0-65c7-44c0-bfec-7b47d8f52ddf/placeHolder", this.lang, ""),
            "control": {"id":"8890f7c0-65c7-44c0-bfec-7b47d8f52ddf","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e4a209e4-26d8-4ee1-a702-564d3cfa18b8",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseHead_Name",
            "code": "Name(MomWarehouseHead)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e4a209e4-26d8-4ee1-a702-564d3cfa18b8", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e4a209e4-26d8-4ee1-a702-564d3cfa18b8/placeHolder", this.lang, ""),
            "control": {"id":"e4a209e4-26d8-4ee1-a702-564d3cfa18b8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7a9e5525-a474-494d-9a86-83c3315f5511",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_ID",
            "code": "ID(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7a9e5525-a474-494d-9a86-83c3315f5511", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7a9e5525-a474-494d-9a86-83c3315f5511/placeHolder", this.lang, ""),
            "control": {"id":"7a9e5525-a474-494d-9a86-83c3315f5511","controltype":"text","require":false,"className":""}
        },
        {
            "id": "400696db-140e-469e-969f-1a56edd510d4",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomAffiliatedFactory_MomFactoryName",
            "code": "MomFactoryName(MomAffiliatedFactory)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/400696db-140e-469e-969f-1a56edd510d4", this.lang, "工厂名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/400696db-140e-469e-969f-1a56edd510d4/placeHolder", this.lang, ""),
            "control": {"id":"400696db-140e-469e-969f-1a56edd510d4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7ed02505-a262-4cf6-84ba-a12fa7e0a514",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId",
            "code": "MomReservoirAreaId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7ed02505-a262-4cf6-84ba-a12fa7e0a514", this.lang, "所属库区"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7ed02505-a262-4cf6-84ba-a12fa7e0a514/placeHolder", this.lang, ""),
            "control": {"id":"7ed02505-a262-4cf6-84ba-a12fa7e0a514","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5901287f-7049-483d-8a43-7f3686d6588d",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5901287f-7049-483d-8a43-7f3686d6588d", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5901287f-7049-483d-8a43-7f3686d6588d/placeHolder", this.lang, ""),
            "control": {"id":"5901287f-7049-483d-8a43-7f3686d6588d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5/placeHolder", this.lang, ""),
            "control": {"id":"9bc2b457-a30b-4ffd-ba0d-2559ba6a3be5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "98b23e34-01d4-42a7-8308-157ff7c604f8",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/98b23e34-01d4-42a7-8308-157ff7c604f8", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/98b23e34-01d4-42a7-8308-157ff7c604f8/placeHolder", this.lang, ""),
            "control": {"id":"98b23e34-01d4-42a7-8308-157ff7c604f8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3ce0272c-e776-4540-85a7-188d157b84fc",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomReservoirAreaType",
            "code": "MomReservoirAreaType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3ce0272c-e776-4540-85a7-188d157b84fc", this.lang, "库区类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3ce0272c-e776-4540-85a7-188d157b84fc/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3ce0272c-e776-4540-85a7-188d157b84fc/control/enumValues/0", this.lang, "普通存储")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3ce0272c-e776-4540-85a7-188d157b84fc/control/enumValues/1", this.lang, "烘焙存储")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3ce0272c-e776-4540-85a7-188d157b84fc/control/enumValues/2", this.lang, "在制品存储")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/3ce0272c-e776-4540-85a7-188d157b84fc/control/enumValues/3", this.lang, "超期检修存储")
                    }]
            }
        },
        {
            "id": "9390bb92-65b8-476e-80d2-e4749d058977",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup",
            "code": "MomAssignmentGroup",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9390bb92-65b8-476e-80d2-e4749d058977", this.lang, "所属作业组"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9390bb92-65b8-476e-80d2-e4749d058977/placeHolder", this.lang, ""),
            "control": {"id":"9390bb92-65b8-476e-80d2-e4749d058977","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35233afc-cd93-4dac-b0ea-e0240ed1acfb",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35233afc-cd93-4dac-b0ea-e0240ed1acfb", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35233afc-cd93-4dac-b0ea-e0240ed1acfb/placeHolder", this.lang, ""),
            "control": {"id":"35233afc-cd93-4dac-b0ea-e0240ed1acfb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "72fad5f3-c01d-45ef-baa5-2063afe8679a",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_Workshopld",
            "code": "Workshopld",
            "name": this.langService.transform("QueryScheme/query-scheme-1/72fad5f3-c01d-45ef-baa5-2063afe8679a", this.lang, "数据所属车间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/72fad5f3-c01d-45ef-baa5-2063afe8679a/placeHolder", this.lang, ""),
            "control": {"id":"72fad5f3-c01d-45ef-baa5-2063afe8679a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "71b5f4b7-2993-45df-b61a-42264ff6c205",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_ID",
            "code": "ID(MomWarehouseName)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/71b5f4b7-2993-45df-b61a-42264ff6c205", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/71b5f4b7-2993-45df-b61a-42264ff6c205/placeHolder", this.lang, ""),
            "control": {"id":"71b5f4b7-2993-45df-b61a-42264ff6c205","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6b66009a-5b8c-4aae-a061-7769f6330f22",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomWarehouseName_MomWarehouseName",
            "code": "MomWarehouseName(MomWarehouseName)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6b66009a-5b8c-4aae-a061-7769f6330f22", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6b66009a-5b8c-4aae-a061-7769f6330f22/placeHolder", this.lang, ""),
            "control": {"id":"6b66009a-5b8c-4aae-a061-7769f6330f22","controltype":"text","require":false,"className":""}
        },
        {
            "id": "67eeef85-71e3-499a-9c89-7b31e9474542",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_ID",
            "code": "ID(MomAssignmentGroup)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/67eeef85-71e3-499a-9c89-7b31e9474542", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/67eeef85-71e3-499a-9c89-7b31e9474542/placeHolder", this.lang, ""),
            "control": {"id":"67eeef85-71e3-499a-9c89-7b31e9474542","controltype":"text","require":false,"className":""}
        },
        {
            "id": "775db24b-4814-49b6-86e3-19ae48cdfaed",
            "labelCode": "MomReservoirAreaId.MomReservoirAreaId_MomAssignmentGroup_MomTeamName",
            "code": "MomTeamName(MomAssignmentGroup)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/775db24b-4814-49b6-86e3-19ae48cdfaed", this.lang, "班组名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/775db24b-4814-49b6-86e3-19ae48cdfaed/placeHolder", this.lang, ""),
            "control": {"id":"775db24b-4814-49b6-86e3-19ae48cdfaed","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"8eea51d7-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8eea51d7-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"8eea51d7-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "8eea51d7-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"8eea51d7-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8eea51d7-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8eea51d7-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"8eea51d7-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn","className":"","returnFormat":"yyyy-MM-dd"}
        },
        {
            "id": "30225867-07f6-4e1e-90f1-c1dc3ec8bb5d",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30225867-07f6-4e1e-90f1-c1dc3ec8bb5d", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30225867-07f6-4e1e-90f1-c1dc3ec8bb5d/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/30225867-07f6-4e1e-90f1-c1dc3ec8bb5d/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/30225867-07f6-4e1e-90f1-c1dc3ec8bb5d/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "a8d669aa-af1e-453c-b893-ca74ca9f87de",
            "labelCode": "MomDryingMachineStatus",
            "code": "MomDryingMachineStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de", this.lang, "烘机状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/0", this.lang, "空闲中")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/1", this.lang, "烘焙中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/2", this.lang, "保温中")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/3", this.lang, "维修中")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/4", this.lang, "暂停中")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/5", this.lang, "装炉中")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "3166686e-a6e3-46b7-966e-e6d326a4693f",
            "labelCode": "MomDryingMachineName",
            "code": "MomDryingMachineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3166686e-a6e3-46b7-966e-e6d326a4693f", this.lang, "烘机名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3166686e-a6e3-46b7-966e-e6d326a4693f/placeHolder", this.lang, ""),
            "control": {"id":"3166686e-a6e3-46b7-966e-e6d326a4693f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fcaaafe9-a9c6-4386-a881-a8348b98e75d",
            "labelCode": "MomDryingMachineNumber",
            "code": "MomDryingMachineNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fcaaafe9-a9c6-4386-a881-a8348b98e75d", this.lang, "烘机编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fcaaafe9-a9c6-4386-a881-a8348b98e75d/placeHolder", this.lang, ""),
            "control": {"id":"fcaaafe9-a9c6-4386-a881-a8348b98e75d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5634f98d-75bd-474d-a901-b8421043ebe8",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5634f98d-75bd-474d-a901-b8421043ebe8", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5634f98d-75bd-474d-a901-b8421043ebe8/placeHolder", this.lang, ""),
            "control": {"id":"5634f98d-75bd-474d-a901-b8421043ebe8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a8d669aa-af1e-453c-b893-ca74ca9f87de",
            "labelCode": "MomDryingMachineStatus",
            "code": "MomDryingMachineStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de", this.lang, "烘机状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/0", this.lang, "空闲中")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/1", this.lang, "烘焙中")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/2", this.lang, "保温中")
                    },
                    {
                        "value": "3",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/3", this.lang, "维修中")
                    },
                    {
                        "value": "4",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/4", this.lang, "暂停中")
                    },
                    {
                        "value": "5",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/a8d669aa-af1e-453c-b893-ca74ca9f87de/control/enumValues/5", this.lang, "装炉中")
                    }]
            }
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'DGMOMGLSYMHJGL-DGMOMGLSYMHJGLWH-5425355819',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}