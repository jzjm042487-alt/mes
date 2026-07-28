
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
import { DGMOMGLHQYGSPZBRepository } from '../../models/dgmomglhqygspzbrepository';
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
import { rootviewmodelEdit1Handler } from '../../viewmodels/handlers/rootviewmodeledit1handler';
import { rootviewmodeltoolBarItemClick1Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick1handler';
import { rootviewmodeltoolBarItemClick21Handler } from '../../viewmodels/handlers/rootviewmodeltoolbaritemclick21handler';
import { rootFilter1Handler } from '../../viewmodels/handlers/rootfilter1handler';
import { GSTZLISTFrmControllerService as GSTZLISTFrmControllerService1 } from '../../services/gstzlist_frm_controller';
import { DGMOMGLHQYGSPZBProxy } from '../../models/dgmomglhqygspzbproxy';
import { Modalcontainer2173gstzwhRootComponent } from '../../externalcomponents/modalcontainer_2173/gstzwh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_2173' : Modalcontainer2173gstzwhRootComponent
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
        { provide: Repository, useExisting: DGMOMGLHQYGSPZBRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        GSTZLISTFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '2ca6f47b-2534-42a3-8089-c2e3745d1ffd' },
        DGMOMGLHQYGSPZBProxy,
        DGMOMGLHQYGSPZBRepository,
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
        { provide: FORM_ID, useValue: "10e8eff3-f18d-45e3-8d5d-5667012e5a2a" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodeltoolBarItemClick21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootFilter1Handler, multi: true },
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
        "id": "toolBarItem-dur7",
        "text": this.langService.transform("toolBarItem-dur7", this.lang, "修改"),
        "resourceId": "toolBarItem-dur7",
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
        'toolBarItem-dur7': false,
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': false,
        'button-view': false,
        'toolBarItem-dur7': false,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodeltoolBarItemClick1(args);
                break;
            case 'button-view': 
                this.viewModel.View1(args);
                break;
            case 'toolBarItem-dur7': 
                this.viewModel.rootviewmodelopenDialog2(args);
                break;
            case 'button-delete': 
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
            "id": "2a69b20d-3aba-4bd1-aab6-cbf601ff466f",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2a69b20d-3aba-4bd1-aab6-cbf601ff466f", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2a69b20d-3aba-4bd1-aab6-cbf601ff466f/placeHolder", this.lang, ""),
            "control": {"id":"2a69b20d-3aba-4bd1-aab6-cbf601ff466f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b7969caf-5906-4e27-a766-c785aa6e4ca6",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b7969caf-5906-4e27-a766-c785aa6e4ca6", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b7969caf-5906-4e27-a766-c785aa6e4ca6/placeHolder", this.lang, ""),
            "control": {"id":"b7969caf-5906-4e27-a766-c785aa6e4ca6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "a224968b-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a224968b-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a224968b-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"a224968b-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a224968b-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a224968b-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a224968b-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"a224968b-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "a224968b-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a224968b-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a224968b-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"a224968b-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a224968b-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a224968b-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a224968b-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"a224968b-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "6b5ebfee-6cba-4f4a-8071-0eefca28f0b2",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6b5ebfee-6cba-4f4a-8071-0eefca28f0b2/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "3aa22b5b-f042-4db2-968f-10269976497f",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId",
            "code": "MomDispatcherOrderId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3aa22b5b-f042-4db2-968f-10269976497f", this.lang, "派工单Id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3aa22b5b-f042-4db2-968f-10269976497f/placeHolder", this.lang, ""),
            "control": {"id":"3aa22b5b-f042-4db2-968f-10269976497f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "591525cc-3faf-41b5-8240-7a866e631d69",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/591525cc-3faf-41b5-8240-7a866e631d69", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/591525cc-3faf-41b5-8240-7a866e631d69/placeHolder", this.lang, ""),
            "control": {"id":"591525cc-3faf-41b5-8240-7a866e631d69","controltype":"text","require":false,"className":""}
        },
        {
            "id": "97d71b78-d16b-4e6c-bf7e-76829c38b1cd",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_batchComponentOrderId",
            "code": "batchComponentOrderId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/97d71b78-d16b-4e6c-bf7e-76829c38b1cd", this.lang, "零件订单分批ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/97d71b78-d16b-4e6c-bf7e-76829c38b1cd/placeHolder", this.lang, ""),
            "control": {"id":"97d71b78-d16b-4e6c-bf7e-76829c38b1cd","controltype":"text","require":false,"className":""}
        },
        {
            "id": "178470e4-90ab-45c4-b73d-4ec8e325caae",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_partOrderPlanId",
            "code": "partOrderPlanId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/178470e4-90ab-45c4-b73d-4ec8e325caae", this.lang, "部件订单ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/178470e4-90ab-45c4-b73d-4ec8e325caae/placeHolder", this.lang, ""),
            "control": {"id":"178470e4-90ab-45c4-b73d-4ec8e325caae","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ad7f7176-9514-424b-b528-dd9a2c4d2409",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_materialId",
            "code": "materialId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad7f7176-9514-424b-b528-dd9a2c4d2409", this.lang, "物料ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad7f7176-9514-424b-b528-dd9a2c4d2409/placeHolder", this.lang, ""),
            "control": {"id":"ad7f7176-9514-424b-b528-dd9a2c4d2409","controltype":"text","require":false,"className":""}
        },
        {
            "id": "16f7a357-9b89-40d0-b40c-a1dce8baffe6",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_componentGid",
            "code": "componentGid",
            "name": this.langService.transform("QueryScheme/query-scheme-1/16f7a357-9b89-40d0-b40c-a1dce8baffe6", this.lang, "零件清单ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/16f7a357-9b89-40d0-b40c-a1dce8baffe6/placeHolder", this.lang, ""),
            "control": {"id":"16f7a357-9b89-40d0-b40c-a1dce8baffe6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "10655bf8-68ea-4b5e-b36e-37816267da6f",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_routingDetailId",
            "code": "routingDetailId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/10655bf8-68ea-4b5e-b36e-37816267da6f", this.lang, "工艺路线明细ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/10655bf8-68ea-4b5e-b36e-37816267da6f/placeHolder", this.lang, ""),
            "control": {"id":"10655bf8-68ea-4b5e-b36e-37816267da6f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a6e362fd-d6f3-4201-ae21-3b837391f33f",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_weldingTaskId",
            "code": "weldingTaskId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a6e362fd-d6f3-4201-ae21-3b837391f33f", this.lang, "焊接任务ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a6e362fd-d6f3-4201-ae21-3b837391f33f/placeHolder", this.lang, ""),
            "control": {"id":"a6e362fd-d6f3-4201-ae21-3b837391f33f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e9437e84-9ad5-45eb-a0b2-5707e3e06cb8",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_batchNo",
            "code": "batchNo",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e9437e84-9ad5-45eb-a0b2-5707e3e06cb8", this.lang, "批次号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e9437e84-9ad5-45eb-a0b2-5707e3e06cb8/placeHolder", this.lang, ""),
            "control": {"id":"e9437e84-9ad5-45eb-a0b2-5707e3e06cb8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "67c3981d-39e2-4314-81df-cf7c26dec5dd",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_qty",
            "code": "qty",
            "name": this.langService.transform("QueryScheme/query-scheme-1/67c3981d-39e2-4314-81df-cf7c26dec5dd", this.lang, "计划数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/67c3981d-39e2-4314-81df-cf7c26dec5dd/placeHolder", this.lang, ""),
            "control": {"id":"67c3981d-39e2-4314-81df-cf7c26dec5dd","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "4db781fc-ceb2-4e3d-be89-eb9c667a0117",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_finishedNum",
            "code": "finishedNum",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4db781fc-ceb2-4e3d-be89-eb9c667a0117", this.lang, "已报数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4db781fc-ceb2-4e3d-be89-eb9c667a0117/placeHolder", this.lang, ""),
            "control": {"id":"4db781fc-ceb2-4e3d-be89-eb9c667a0117","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "7442756d-8b45-4179-9123-04aca0ac4f8e",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_wasteQty",
            "code": "wasteQty",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7442756d-8b45-4179-9123-04aca0ac4f8e", this.lang, "报废数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7442756d-8b45-4179-9123-04aca0ac4f8e/placeHolder", this.lang, ""),
            "control": {"id":"7442756d-8b45-4179-9123-04aca0ac4f8e","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad0e85d3-99e0-4e2f-af79-bbe237e206e0", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad0e85d3-99e0-4e2f-af79-bbe237e206e0/placeHolder", this.lang, ""),
            "control": {"id":"ad0e85d3-99e0-4e2f-af79-bbe237e206e0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "63d339cf-c75c-4dee-8de9-feb75d58dd83",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/63d339cf-c75c-4dee-8de9-feb75d58dd83", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/63d339cf-c75c-4dee-8de9-feb75d58dd83/placeHolder", this.lang, ""),
            "control": {"id":"63d339cf-c75c-4dee-8de9-feb75d58dd83","controltype":"text","require":false,"className":""}
        },
        {
            "id": "98dcb29b-6284-4d3d-abf7-cf037af4cb8d",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingName",
            "code": "partsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/98dcb29b-6284-4d3d-abf7-cf037af4cb8d", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/98dcb29b-6284-4d3d-abf7-cf037af4cb8d/placeHolder", this.lang, ""),
            "control": {"id":"98dcb29b-6284-4d3d-abf7-cf037af4cb8d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "128c886c-1ef6-48c6-8646-a019560093b5",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
            "code": "componentDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/128c886c-1ef6-48c6-8646-a019560093b5", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/128c886c-1ef6-48c6-8646-a019560093b5/placeHolder", this.lang, ""),
            "control": {"id":"128c886c-1ef6-48c6-8646-a019560093b5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "78a2fa82-96a9-4263-8756-2e7d23be8bc5",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingName",
            "code": "componentDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/78a2fa82-96a9-4263-8756-2e7d23be8bc5", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/78a2fa82-96a9-4263-8756-2e7d23be8bc5/placeHolder", this.lang, ""),
            "control": {"id":"78a2fa82-96a9-4263-8756-2e7d23be8bc5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eed4238b-c3ec-48f6-9337-92ae2305de1d",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processName",
            "code": "processName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/eed4238b-c3ec-48f6-9337-92ae2305de1d", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/eed4238b-c3ec-48f6-9337-92ae2305de1d/placeHolder", this.lang, ""),
            "control": {"id":"eed4238b-c3ec-48f6-9337-92ae2305de1d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2596915c-06ce-4f41-a161-b72172dff4ed",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processContent",
            "code": "processContent",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2596915c-06ce-4f41-a161-b72172dff4ed", this.lang, "工序内容"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2596915c-06ce-4f41-a161-b72172dff4ed/placeHolder", this.lang, ""),
            "control": {"id":"2596915c-06ce-4f41-a161-b72172dff4ed","controltype":"text","require":false,"className":""}
        },
        {
            "id": "549133d3-e739-4e2a-b771-dfe09aaa821d",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
            "code": "processNo",
            "name": this.langService.transform("QueryScheme/query-scheme-1/549133d3-e739-4e2a-b771-dfe09aaa821d", this.lang, "工序编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/549133d3-e739-4e2a-b771-dfe09aaa821d/placeHolder", this.lang, ""),
            "control": {"id":"549133d3-e739-4e2a-b771-dfe09aaa821d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processSerialNumber",
            "code": "processSerialNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb", this.lang, "工序序号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb/placeHolder", this.lang, ""),
            "control": {"id":"e9ea57cc-5373-4c4e-bc69-7e7c6aad21bb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6ace948d-252e-4fd9-92f7-16bc87c233df",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_singleManHour",
            "code": "singleManHour",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6ace948d-252e-4fd9-92f7-16bc87c233df", this.lang, "单件工时(分钟)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6ace948d-252e-4fd9-92f7-16bc87c233df/placeHolder", this.lang, ""),
            "control": {"id":"6ace948d-252e-4fd9-92f7-16bc87c233df","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "bd7c670b-77de-4bc7-8441-30642494f1ae",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_quasiManHour",
            "code": "quasiManHour",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bd7c670b-77de-4bc7-8441-30642494f1ae", this.lang, "准结工时(分钟)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bd7c670b-77de-4bc7-8441-30642494f1ae/placeHolder", this.lang, ""),
            "control": {"id":"bd7c670b-77de-4bc7-8441-30642494f1ae","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "909bec01-4516-4399-9322-4f1a04b8cb0f",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_baseTotalManHour",
            "code": "baseTotalManHour",
            "name": this.langService.transform("QueryScheme/query-scheme-1/909bec01-4516-4399-9322-4f1a04b8cb0f", this.lang, "合计工时(分钟)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/909bec01-4516-4399-9322-4f1a04b8cb0f/placeHolder", this.lang, ""),
            "control": {"id":"909bec01-4516-4399-9322-4f1a04b8cb0f","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "9cfbe670-7e00-4c17-a173-90e25e4c146d",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_beginDate",
            "code": "beginDate",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9cfbe670-7e00-4c17-a173-90e25e4c146d", this.lang, "计划开始时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9cfbe670-7e00-4c17-a173-90e25e4c146d/placeHolder", this.lang, ""),
            "control": {"id":"9cfbe670-7e00-4c17-a173-90e25e4c146d","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "b62a7f0d-e467-4771-a4e3-a2221882d56e",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_endDate",
            "code": "endDate",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b62a7f0d-e467-4771-a4e3-a2221882d56e", this.lang, "计划结束时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b62a7f0d-e467-4771-a4e3-a2221882d56e/placeHolder", this.lang, ""),
            "control": {"id":"b62a7f0d-e467-4771-a4e3-a2221882d56e","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "f25fb2fb-27ea-46a9-84ba-2408afbeb030",
            "labelCode": "MomOriginalWorkHours",
            "code": "MomOriginalWorkHours",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f25fb2fb-27ea-46a9-84ba-2408afbeb030", this.lang, "原始工时"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f25fb2fb-27ea-46a9-84ba-2408afbeb030/placeHolder", this.lang, ""),
            "control": {"id":"f25fb2fb-27ea-46a9-84ba-2408afbeb030","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "d64dff96-7ed2-4dc4-9910-9d6c0683c5f0",
            "labelCode": "MomActualHour",
            "code": "MomActualHour",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d64dff96-7ed2-4dc4-9910-9d6c0683c5f0", this.lang, "调整工时"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d64dff96-7ed2-4dc4-9910-9d6c0683c5f0/placeHolder", this.lang, ""),
            "control": {"id":"d64dff96-7ed2-4dc4-9910-9d6c0683c5f0","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
            "labelCode": "MomAuditStatus",
            "code": "MomAuditStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9", this.lang, "审核状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/0", this.lang, "未审核")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/1", this.lang, "审核通过")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/2", this.lang, "驳回")
                    }]
            }
        },
        {
            "id": "76ec2074-48e7-45c9-80d5-cffc42cb66e9",
            "labelCode": "MomAuditUser.MomAuditUser",
            "code": "MomAuditUser",
            "name": this.langService.transform("QueryScheme/query-scheme-1/76ec2074-48e7-45c9-80d5-cffc42cb66e9", this.lang, "审核人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/76ec2074-48e7-45c9-80d5-cffc42cb66e9/placeHolder", this.lang, ""),
            "control": {"id":"76ec2074-48e7-45c9-80d5-cffc42cb66e9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d1d4ee53-cabc-4e1a-ae4d-babce215dec0",
            "labelCode": "MomAuditUser.MomAuditUser_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d1d4ee53-cabc-4e1a-ae4d-babce215dec0", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d1d4ee53-cabc-4e1a-ae4d-babce215dec0/placeHolder", this.lang, ""),
            "control": {"id":"d1d4ee53-cabc-4e1a-ae4d-babce215dec0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e5488b0a-69b5-410d-b070-f460b6cf0c7c",
            "labelCode": "MomAuditUser.MomAuditUser_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e5488b0a-69b5-410d-b070-f460b6cf0c7c", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e5488b0a-69b5-410d-b070-f460b6cf0c7c/placeHolder", this.lang, ""),
            "control": {"id":"e5488b0a-69b5-410d-b070-f460b6cf0c7c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d3deeec7-8223-45a4-a93c-bc50206d97ab",
            "labelCode": "MomAuditUser.MomAuditUser_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d3deeec7-8223-45a4-a93c-bc50206d97ab", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d3deeec7-8223-45a4-a93c-bc50206d97ab/placeHolder", this.lang, ""),
            "control": {"id":"d3deeec7-8223-45a4-a93c-bc50206d97ab","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ad5d78e3-de74-48af-9d45-8d56b6a12e75",
            "labelCode": "MomAuditTime",
            "code": "MomAuditTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad5d78e3-de74-48af-9d45-8d56b6a12e75", this.lang, "审核时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad5d78e3-de74-48af-9d45-8d56b6a12e75/placeHolder", this.lang, ""),
            "control": {"id":"ad5d78e3-de74-48af-9d45-8d56b6a12e75","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "3c91fd35-5dd0-4fdd-82bd-46048a488156",
            "labelCode": "MomAdjuster.MomAdjuster",
            "code": "MomAdjuster",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3c91fd35-5dd0-4fdd-82bd-46048a488156", this.lang, "调整人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3c91fd35-5dd0-4fdd-82bd-46048a488156/placeHolder", this.lang, ""),
            "control": {"id":"3c91fd35-5dd0-4fdd-82bd-46048a488156","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6cf1b78b-965d-49d0-b458-2525506414fb",
            "labelCode": "MomAdjuster.MomAdjuster_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6cf1b78b-965d-49d0-b458-2525506414fb", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6cf1b78b-965d-49d0-b458-2525506414fb/placeHolder", this.lang, ""),
            "control": {"id":"6cf1b78b-965d-49d0-b458-2525506414fb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ee92e061-b30b-4afa-af9d-3ecfe05ce627",
            "labelCode": "MomAdjuster.MomAdjuster_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ee92e061-b30b-4afa-af9d-3ecfe05ce627", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ee92e061-b30b-4afa-af9d-3ecfe05ce627/placeHolder", this.lang, ""),
            "control": {"id":"ee92e061-b30b-4afa-af9d-3ecfe05ce627","controltype":"text","require":false,"className":""}
        },
        {
            "id": "100b6506-24ef-45cd-8b0a-e2c9a8378d2f",
            "labelCode": "MomAdjuster.MomAdjuster_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/100b6506-24ef-45cd-8b0a-e2c9a8378d2f", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/100b6506-24ef-45cd-8b0a-e2c9a8378d2f/placeHolder", this.lang, ""),
            "control": {"id":"100b6506-24ef-45cd-8b0a-e2c9a8378d2f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
            "labelCode": "MomAdjustTime",
            "code": "MomAdjustTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7e6d52ae-9b37-46f4-82c2-d813b43842e2", this.lang, "调整时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7e6d52ae-9b37-46f4-82c2-d813b43842e2/placeHolder", this.lang, ""),
            "control": {"id":"7e6d52ae-9b37-46f4-82c2-d813b43842e2","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "30939dac-57f9-4ed8-8361-437fbcaa760f",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30939dac-57f9-4ed8-8361-437fbcaa760f", this.lang, "流程号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30939dac-57f9-4ed8-8361-437fbcaa760f/placeHolder", this.lang, ""),
            "control": {"id":"30939dac-57f9-4ed8-8361-437fbcaa760f","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "ad0e85d3-99e0-4e2f-af79-bbe237e206e0",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_jobNumber",
            "code": "jobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ad0e85d3-99e0-4e2f-af79-bbe237e206e0", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ad0e85d3-99e0-4e2f-af79-bbe237e206e0/placeHolder", this.lang, ""),
            "control": {"id":"ad0e85d3-99e0-4e2f-af79-bbe237e206e0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "63d339cf-c75c-4dee-8de9-feb75d58dd83",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_partsDrawingNumber",
            "code": "partsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/63d339cf-c75c-4dee-8de9-feb75d58dd83", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/63d339cf-c75c-4dee-8de9-feb75d58dd83/placeHolder", this.lang, ""),
            "control": {"id":"63d339cf-c75c-4dee-8de9-feb75d58dd83","controltype":"text","require":false,"className":""}
        },
        {
            "id": "128c886c-1ef6-48c6-8646-a019560093b5",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_componentDrawingNumber",
            "code": "componentDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/128c886c-1ef6-48c6-8646-a019560093b5", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/128c886c-1ef6-48c6-8646-a019560093b5/placeHolder", this.lang, ""),
            "control": {"id":"128c886c-1ef6-48c6-8646-a019560093b5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "30939dac-57f9-4ed8-8361-437fbcaa760f",
            "labelCode": "MomCodeNumber",
            "code": "MomCodeNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30939dac-57f9-4ed8-8361-437fbcaa760f", this.lang, "流程号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30939dac-57f9-4ed8-8361-437fbcaa760f/placeHolder", this.lang, ""),
            "control": {"id":"30939dac-57f9-4ed8-8361-437fbcaa760f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6e16b968-39ef-463b-91bc-074ee7ef4fb9",
            "labelCode": "MomAuditStatus",
            "code": "MomAuditStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9", this.lang, "审核状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/0", this.lang, "未审核")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/1", this.lang, "审核通过")
                    },
                    {
                        "value": "2",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/6e16b968-39ef-463b-91bc-074ee7ef4fb9/control/enumValues/2", this.lang, "驳回")
                    }]
            }
        },
        {
            "id": "7e6d52ae-9b37-46f4-82c2-d813b43842e2",
            "labelCode": "MomAdjustTime",
            "code": "MomAdjustTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7e6d52ae-9b37-46f4-82c2-d813b43842e2", this.lang, "调整时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7e6d52ae-9b37-46f4-82c2-d813b43842e2/placeHolder", this.lang, ""),
            "control": {"id":"7e6d52ae-9b37-46f4-82c2-d813b43842e2","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "549133d3-e739-4e2a-b771-dfe09aaa821d",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processNo",
            "code": "processNo",
            "name": this.langService.transform("QueryScheme/query-scheme-1/549133d3-e739-4e2a-b771-dfe09aaa821d", this.lang, "工序编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/549133d3-e739-4e2a-b771-dfe09aaa821d/placeHolder", this.lang, ""),
            "control": {"id":"549133d3-e739-4e2a-b771-dfe09aaa821d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "eed4238b-c3ec-48f6-9337-92ae2305de1d",
            "labelCode": "MomDispatcherOrderId.MomDispatcherOrderId_processName",
            "code": "processName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/eed4238b-c3ec-48f6-9337-92ae2305de1d", this.lang, "工序名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/eed4238b-c3ec-48f6-9337-92ae2305de1d/placeHolder", this.lang, ""),
            "control": {"id":"eed4238b-c3ec-48f6-9337-92ae2305de1d","controltype":"text","require":false,"className":""}
        }]
                
                
}