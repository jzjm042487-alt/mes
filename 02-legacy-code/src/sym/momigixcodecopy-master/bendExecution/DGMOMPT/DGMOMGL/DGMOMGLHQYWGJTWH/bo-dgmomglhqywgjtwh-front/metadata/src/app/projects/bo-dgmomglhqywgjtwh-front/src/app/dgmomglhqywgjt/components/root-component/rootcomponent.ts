
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { ExceptionHandler } from '@farris/command-services';
import { FrameworkSessionService, UriService } from '@farris/bef';
import { FrameworkService } from '@gsp-sys/rtf-common';
import { ApplicationParamService } from '@farris/command-services';
import { EventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { FARRIS_FORM_COMPONENTS } from '@farris/command-services';
import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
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
import { DGMOMGLHQYWGJTWHRepository } from '../../models/dgmomglhqywgjtwhrepository';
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
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelmymethod2Handler } from '../../viewmodels/handlers/rootviewmodelmymethod2handler';
import { rootviewmodelmydelete1Handler } from '../../viewmodels/handlers/rootviewmodelmydelete1handler';
import { DGMOMGLHQYWGJTFrmControllerService as DGMOMGLHQYWGJTFrmControllerService1 } from '../../services/dgmomglhqywgjt_frm_controller';
import { DGMOMGLHQYWGJTWHProxy } from '../../models/dgmomglhqywgjtwhproxy';
import { Modalcontainer1469dgmomglhqywgjtcardRootComponent } from '../../externalcomponents/modalcontainer_1469/dgmomglhqywgjtcard/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_1469' : Modalcontainer1469dgmomglhqywgjtcardRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYWGJTWHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLHQYWGJTFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DGMOMGLHQYWGJTWHProxy,
        DGMOMGLHQYWGJTWHRepository,
        { provide: ViewModel, useClass: RootViewmodel },
        { provide: Declaration, useClass: EventDeclaration },
        { provide: TranslateToken, useExisting: LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: false},
        VerifyDetailService,
        { provide: WFSubmiteService, useClass: WFSubmiteService },
        { provide: CloudprintService, useClass: CloudprintService },
        { provide: WFFlowchartService, useClass: WFFlowchartService },
        FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS,
        FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS,

        AppContext,
        ComponentManagerService,
        { provide: PARAM_TYPE_TRANSFORM_TOKEN, useValue: false },
        { provide: FORM_ID, useValue: "11d51f10-fbcc-4a91-a3da-7e5d996716b3" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmydelete1Handler, multi: true },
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
        this.stateMachine.stateChange.subscribe(() => {
            const pageHeaderToolbarToolbarItemsstates = {
                'button-add': !this.viewModel.stateMachine['canAdd'],
                'button-edit': !this.viewModel.stateMachine['canEdit'],
                'button-view': !this.viewModel.stateMachine['canView'],
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
            'button-view': false,
            'button-delete': true,
        }
            this.pageHeaderToolbarToolbarItemsVisibleStates.next(pageHeaderToolbarToolbarItemsvisibleStates);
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

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelmymethod1(args);
                break;
            case 'button-view': 
                this.viewModel.rootviewmodelmymethod2(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelmydelete1(args);
                break;
        }
    }
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    sectionsToolbarStates = new BehaviorSubject({});
    sectionsToolbarVisibleStates = new BehaviorSubject({});
    querySchemeSection = {
        position: 'inHead',
        contents: [
        ]
    }
    SectionqueryschemesectionMainTitle = this.langService.transform("Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("QueryScheme/query-scheme-1/filterText", this.lang, "筛选");
    QuerySolutionqueryscheme1 = this.langService.transform("query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "00a62bd4-7565-4384-a804-45e304fab601",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/00a62bd4-7565-4384-a804-45e304fab601", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/00a62bd4-7565-4384-a804-45e304fab601/placeHolder", this.lang, ""),
            "control": {"id":"00a62bd4-7565-4384-a804-45e304fab601","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0c3d1a8e-ec19-4268-b3a4-16470771da0a",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0c3d1a8e-ec19-4268-b3a4-16470771da0a", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0c3d1a8e-ec19-4268-b3a4-16470771da0a/placeHolder", this.lang, ""),
            "control": {"id":"0c3d1a8e-ec19-4268-b3a4-16470771da0a","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "5f608d9a-b581-463e-bfab-e9b1c097444d",
            "labelCode": "MombendCode",
            "code": "MombendCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5f608d9a-b581-463e-bfab-e9b1c097444d", this.lang, "简图编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5f608d9a-b581-463e-bfab-e9b1c097444d/placeHolder", this.lang, ""),
            "control": {"id":"5f608d9a-b581-463e-bfab-e9b1c097444d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b315fa17-431e-45f1-9ee6-cc4f2dc93898",
            "labelCode": "MombendName",
            "code": "MombendName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b315fa17-431e-45f1-9ee6-cc4f2dc93898", this.lang, "简图名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b315fa17-431e-45f1-9ee6-cc4f2dc93898/placeHolder", this.lang, ""),
            "control": {"id":"b315fa17-431e-45f1-9ee6-cc4f2dc93898","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5894cd0b-fc61-413f-a4a3-8815e00c9d5c",
            "labelCode": "MomLeftStrSecLength",
            "code": "MomLeftStrSecLength",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5894cd0b-fc61-413f-a4a3-8815e00c9d5c", this.lang, "左侧直段长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5894cd0b-fc61-413f-a4a3-8815e00c9d5c/placeHolder", this.lang, ""),
            "control": {"id":"5894cd0b-fc61-413f-a4a3-8815e00c9d5c","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "b988dd2e-a318-4ba8-a259-896b6f903b1b",
            "labelCode": "MomRightStrSecLength",
            "code": "MomRightStrSecLength",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b988dd2e-a318-4ba8-a259-896b6f903b1b", this.lang, "右侧直段长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b988dd2e-a318-4ba8-a259-896b6f903b1b/placeHolder", this.lang, ""),
            "control": {"id":"b988dd2e-a318-4ba8-a259-896b6f903b1b","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "06967861-8580-45bc-9635-052f4e4351bf",
            "labelCode": "MomBendingRadius",
            "code": "MomBendingRadius",
            "name": this.langService.transform("QueryScheme/query-scheme-1/06967861-8580-45bc-9635-052f4e4351bf", this.lang, "弯曲半径"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/06967861-8580-45bc-9635-052f4e4351bf/placeHolder", this.lang, ""),
            "control": {"id":"06967861-8580-45bc-9635-052f4e4351bf","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1afb7cb6-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"1afb7cb6-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1afb7cb6-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"1afb7cb6-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "1afb7cb6-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"1afb7cb6-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1afb7cb6-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1afb7cb6-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"1afb7cb6-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "38877ecf-af5b-4441-af34-299ec48c3d62",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/38877ecf-af5b-4441-af34-299ec48c3d62", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/38877ecf-af5b-4441-af34-299ec48c3d62/placeHolder", this.lang, ""),
            "control": {"id":"38877ecf-af5b-4441-af34-299ec48c3d62","controltype":"text","require":false,"className":""}
        },
        {
            "id": "501adf02-e03c-4392-a797-0f9b97849c4c",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/501adf02-e03c-4392-a797-0f9b97849c4c/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "b10ea0f0-4fd6-49ff-a18a-f466a068f905",
            "labelCode": "MomDrawFileUP.AttachmentId",
            "code": "AttachmentId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-4fd6-49ff-a18a-f466a068f905", this.lang, "附件Id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-4fd6-49ff-a18a-f466a068f905/placeHolder", this.lang, ""),
            "control": {"id":"b10ea0f0-4fd6-49ff-a18a-f466a068f905","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b10ea0f0-1497-4526-86f9-290aab400e0b",
            "labelCode": "MomDrawFileUP.FileName",
            "code": "FileName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-1497-4526-86f9-290aab400e0b", this.lang, "附件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-1497-4526-86f9-290aab400e0b/placeHolder", this.lang, ""),
            "control": {"id":"b10ea0f0-1497-4526-86f9-290aab400e0b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b10ea0f0-dd56-4cab-a54b-577a65f9eb6e",
            "labelCode": "MomDrawFileUP.FileSize",
            "code": "FileSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-dd56-4cab-a54b-577a65f9eb6e", this.lang, "附件大小"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-dd56-4cab-a54b-577a65f9eb6e/placeHolder", this.lang, ""),
            "control": {"id":"b10ea0f0-dd56-4cab-a54b-577a65f9eb6e","controltype":"number","require":false,"className":"","textAlign":"left","precision":8,"isBigNumber":false}
        },
        {
            "id": "b10ea0f0-a1f5-4f6c-9c82-ddb10864c652",
            "labelCode": "MomDrawFileUP.FileCreateTime",
            "code": "FileCreateTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-a1f5-4f6c-9c82-ddb10864c652", this.lang, "附件上传时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b10ea0f0-a1f5-4f6c-9c82-ddb10864c652/placeHolder", this.lang, ""),
            "control": {"id":"b10ea0f0-a1f5-4f6c-9c82-ddb10864c652","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "5f608d9a-b581-463e-bfab-e9b1c097444d",
            "labelCode": "MombendCode",
            "code": "MombendCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5f608d9a-b581-463e-bfab-e9b1c097444d", this.lang, "简图编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5f608d9a-b581-463e-bfab-e9b1c097444d/placeHolder", this.lang, ""),
            "control": {"id":"5f608d9a-b581-463e-bfab-e9b1c097444d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b315fa17-431e-45f1-9ee6-cc4f2dc93898",
            "labelCode": "MombendName",
            "code": "MombendName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b315fa17-431e-45f1-9ee6-cc4f2dc93898", this.lang, "简图名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b315fa17-431e-45f1-9ee6-cc4f2dc93898/placeHolder", this.lang, ""),
            "control": {"id":"b315fa17-431e-45f1-9ee6-cc4f2dc93898","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'SaveClick',
        token: 'DGMOMGLHQYWGJT-DGMOMGLHQYWGJTCard-456391388',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}