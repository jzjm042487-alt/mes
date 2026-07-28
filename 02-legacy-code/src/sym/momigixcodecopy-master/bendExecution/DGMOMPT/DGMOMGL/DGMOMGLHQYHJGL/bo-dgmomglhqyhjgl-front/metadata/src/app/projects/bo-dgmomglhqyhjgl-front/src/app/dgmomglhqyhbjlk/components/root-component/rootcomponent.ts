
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
import { DGMOMGLHQYHBJLKRepository } from '../../models/dgmomglhqyhbjlkrepository';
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
import { DGMOMGLHQYHBJLKProxy } from '../../models/dgmomglhqyhbjlkproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHBJLKRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '39dc3af9-1a6e-4757-a696-511a3a6d2239' },
        DGMOMGLHQYHBJLKProxy,
        DGMOMGLHQYHBJLKRepository,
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
        { provide: FORM_ID, useValue: "63435f68-f7ef-4853-87ac-91f356e21dc5" },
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
            "id": "6130d077-2fd6-4ef3-acfa-a7a7697acb12",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6130d077-2fd6-4ef3-acfa-a7a7697acb12", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6130d077-2fd6-4ef3-acfa-a7a7697acb12/placeHolder", this.lang, ""),
            "control": {"id":"6130d077-2fd6-4ef3-acfa-a7a7697acb12","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "d6572600-b640-4010-b2af-fd480c65a24c",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d6572600-b640-4010-b2af-fd480c65a24c", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d6572600-b640-4010-b2af-fd480c65a24c/placeHolder", this.lang, ""),
            "control": {"id":"d6572600-b640-4010-b2af-fd480c65a24c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "1a02c1b9-0ab2-4ad8-8be3-50186469859f",
            "labelCode": "MomHJGLId.MomHJGLId",
            "code": "MomHJGLId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f", this.lang, "烘机管理id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f/placeHolder", this.lang, ""),
            "control": {"id":"1a02c1b9-0ab2-4ad8-8be3-50186469859f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "66a71163-c17c-44c6-863a-beea77ef2451",
            "labelCode": "MomHJGLId.MomHJGLId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/66a71163-c17c-44c6-863a-beea77ef2451", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/66a71163-c17c-44c6-863a-beea77ef2451/placeHolder", this.lang, ""),
            "control": {"id":"66a71163-c17c-44c6-863a-beea77ef2451","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ecd3fc11-21b1-4cb1-8758-003fc9188e22",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineNumber",
            "code": "MomDryingMachineNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ecd3fc11-21b1-4cb1-8758-003fc9188e22", this.lang, "烘机编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ecd3fc11-21b1-4cb1-8758-003fc9188e22/placeHolder", this.lang, ""),
            "control": {"id":"ecd3fc11-21b1-4cb1-8758-003fc9188e22","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7b7e053a-4909-46c0-af40-f50b5fab13e8",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineName",
            "code": "MomDryingMachineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7b7e053a-4909-46c0-af40-f50b5fab13e8", this.lang, "烘机名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7b7e053a-4909-46c0-af40-f50b5fab13e8/placeHolder", this.lang, ""),
            "control": {"id":"7b7e053a-4909-46c0-af40-f50b5fab13e8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f1e948fd-fba6-4d70-90fc-5f2e82256c4a",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineType",
            "code": "MomDryingMachineType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a", this.lang, "烘机类型"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a/control/enumValues/0", this.lang, "常规")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a/control/enumValues/1", this.lang, "核电")
                    }]
            }
        },
        {
            "id": "794967ec-b0df-4fab-bd7e-30c0987e1d06",
            "labelCode": "MomInventoryId.MomInventoryId",
            "code": "MomInventoryId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06", this.lang, "库存明细id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06/placeHolder", this.lang, ""),
            "control": {"id":"794967ec-b0df-4fab-bd7e-30c0987e1d06","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3c4ca620-610a-43c1-8bb1-1af37ef9cf02",
            "labelCode": "MomInventoryId.MomInventoryId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3c4ca620-610a-43c1-8bb1-1af37ef9cf02", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3c4ca620-610a-43c1-8bb1-1af37ef9cf02/placeHolder", this.lang, ""),
            "control": {"id":"3c4ca620-610a-43c1-8bb1-1af37ef9cf02","controltype":"text","require":false,"className":""}
        },
        {
            "id": "17fcfbe8-b7c7-4137-91d6-6686551545be",
            "labelCode": "MomInventoryId.MomInventoryId_MomMaterialId",
            "code": "MomMaterialId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/17fcfbe8-b7c7-4137-91d6-6686551545be", this.lang, "物料信息id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/17fcfbe8-b7c7-4137-91d6-6686551545be/placeHolder", this.lang, ""),
            "control": {"id":"17fcfbe8-b7c7-4137-91d6-6686551545be","controltype":"text","require":false,"className":""}
        },
        {
            "id": "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
            "labelCode": "MomInventoryId.MomInventoryId_MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de62522c-64b2-4cd4-8fa0-abb72dbdcbde", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de62522c-64b2-4cd4-8fa0-abb72dbdcbde/placeHolder", this.lang, ""),
            "control": {"id":"de62522c-64b2-4cd4-8fa0-abb72dbdcbde","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7468c0a1-1ad7-4d5b-964c-60ad61218b49",
            "labelCode": "MomInventoryId.MomInventoryId_MomPhysicallnventory",
            "code": "MomPhysicallnventory",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7468c0a1-1ad7-4d5b-964c-60ad61218b49", this.lang, "实物库存"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7468c0a1-1ad7-4d5b-964c-60ad61218b49/placeHolder", this.lang, ""),
            "control": {"id":"7468c0a1-1ad7-4d5b-964c-60ad61218b49","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "5fb6a2d4-18e7-4e48-b413-e263692561a1",
            "labelCode": "MomInventoryId.MomInventoryId_MomPeriodValidity",
            "code": "MomPeriodValidity",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5fb6a2d4-18e7-4e48-b413-e263692561a1", this.lang, "有效期"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5fb6a2d4-18e7-4e48-b413-e263692561a1/placeHolder", this.lang, ""),
            "control": {"id":"5fb6a2d4-18e7-4e48-b413-e263692561a1","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomPeriodValidity","endFieldCode":"MomPeriodValidity"}
        },
        {
            "id": "072328bf-f60a-4b64-854a-7334a84eea0f",
            "labelCode": "MomInventoryId.MomInventoryId_MomGoodsAllocationId",
            "code": "MomGoodsAllocationId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/072328bf-f60a-4b64-854a-7334a84eea0f", this.lang, "货位id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/072328bf-f60a-4b64-854a-7334a84eea0f/placeHolder", this.lang, ""),
            "control": {"id":"072328bf-f60a-4b64-854a-7334a84eea0f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35d9b771-ad36-403f-9ca4-b303861c6f11",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
            "code": "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35d9b771-ad36-403f-9ca4-b303861c6f11", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35d9b771-ad36-403f-9ca4-b303861c6f11/placeHolder", this.lang, ""),
            "control": {"id":"35d9b771-ad36-403f-9ca4-b303861c6f11","controltype":"text","require":false}
        },
        {
            "id": "092e8d97-f531-4453-8037-3fc8669a0753",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications",
            "code": "MomSpecifications(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/092e8d97-f531-4453-8037-3fc8669a0753", this.lang, "规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/092e8d97-f531-4453-8037-3fc8669a0753/placeHolder", this.lang, ""),
            "control": {"id":"092e8d97-f531-4453-8037-3fc8669a0753","controltype":"text","require":false}
        },
        {
            "id": "75e6a53c-feb4-41c1-a00a-f03da3ac60a0",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode",
            "code": "MomMaterialCode(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/75e6a53c-feb4-41c1-a00a-f03da3ac60a0", this.lang, "物料编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/75e6a53c-feb4-41c1-a00a-f03da3ac60a0/placeHolder", this.lang, ""),
            "control": {"id":"75e6a53c-feb4-41c1-a00a-f03da3ac60a0","controltype":"text","require":false}
        },
        {
            "id": "4cca22ea-fabb-49d3-9571-55173435627b",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName",
            "code": "MomMaterialName(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4cca22ea-fabb-49d3-9571-55173435627b", this.lang, "物料名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4cca22ea-fabb-49d3-9571-55173435627b/placeHolder", this.lang, ""),
            "control": {"id":"4cca22ea-fabb-49d3-9571-55173435627b","controltype":"text","require":false}
        },
        {
            "id": "e4a653c4-20d6-420a-ae24-e0c4531c564b",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit",
            "code": "MomUnit(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e4a653c4-20d6-420a-ae24-e0c4531c564b", this.lang, "单位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e4a653c4-20d6-420a-ae24-e0c4531c564b/placeHolder", this.lang, ""),
            "control": {"id":"e4a653c4-20d6-420a-ae24-e0c4531c564b","controltype":"text","require":false}
        },
        {
            "id": "b733fefb-83df-4323-a86e-3c87ccc45fb9",
            "labelCode": "MomInventoryId.MomInventoryId_MomGoodsAllocation_MomGoodsAllocation",
            "code": "MomGoodsAllocation(MomGoodsAllocationId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b733fefb-83df-4323-a86e-3c87ccc45fb9", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b733fefb-83df-4323-a86e-3c87ccc45fb9/placeHolder", this.lang, ""),
            "control": {"id":"b733fefb-83df-4323-a86e-3c87ccc45fb9","controltype":"text","require":false}
        },
        {
            "id": "6f2af5fd-76a0-4c14-b4aa-9dffedec5b38",
            "labelCode": "MomEmployeeId.MomEmployeeId",
            "code": "MomEmployeeId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38", this.lang, "操作人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38/placeHolder", this.lang, ""),
            "control": {"id":"6f2af5fd-76a0-4c14-b4aa-9dffedec5b38","controltype":"text","require":false,"className":""}
        },
        {
            "id": "99f053ad-05d4-43ba-b2f5-9214ef77cc10",
            "labelCode": "MomEmployeeId.MomEmployeeId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/99f053ad-05d4-43ba-b2f5-9214ef77cc10", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/99f053ad-05d4-43ba-b2f5-9214ef77cc10/placeHolder", this.lang, ""),
            "control": {"id":"99f053ad-05d4-43ba-b2f5-9214ef77cc10","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c6284482-126f-4ebb-95bf-cb911114de92",
            "labelCode": "MomEmployeeId.MomEmployeeId_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c6284482-126f-4ebb-95bf-cb911114de92", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c6284482-126f-4ebb-95bf-cb911114de92/placeHolder", this.lang, ""),
            "control": {"id":"c6284482-126f-4ebb-95bf-cb911114de92","controltype":"text","require":false,"className":""}
        },
        {
            "id": "74273ca4-e472-4bba-a936-00f1e44851e5",
            "labelCode": "MomEmployeeId.MomEmployeeId_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/74273ca4-e472-4bba-a936-00f1e44851e5", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/74273ca4-e472-4bba-a936-00f1e44851e5/placeHolder", this.lang, ""),
            "control": {"id":"74273ca4-e472-4bba-a936-00f1e44851e5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "143899c1-4075-4260-852f-37a40f9ff558",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
            "labelCode": "MomInventoryId.MomInventoryId_MomEndBakingTime",
            "code": "MomEndBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d9d3c7fe-746d-4d24-b8ca-657db4f0e21c", this.lang, "完成烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d9d3c7fe-746d-4d24-b8ca-657db4f0e21c/placeHolder", this.lang, ""),
            "control": {"id":"d9d3c7fe-746d-4d24-b8ca-657db4f0e21c","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomEndBakingTime","endFieldCode":"MomEndBakingTime"}
        },
        {
            "id": "2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7",
            "labelCode": "MomInventoryId.MomInventoryId_MomStartBakingTime",
            "code": "MomStartBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7", this.lang, "开始烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7/placeHolder", this.lang, ""),
            "control": {"id":"2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomStartBakingTime","endFieldCode":"MomStartBakingTime"}
        },
        {
            "id": "110019be-2492-4af1-8d8f-95bebd0185bf",
            "labelCode": "MomInventoryId.MomInventoryId_MomActualMinTemp",
            "code": "MomActualMinTemp",
            "name": this.langService.transform("QueryScheme/query-scheme-1/110019be-2492-4af1-8d8f-95bebd0185bf", this.lang, "实际最低温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/110019be-2492-4af1-8d8f-95bebd0185bf/placeHolder", this.lang, ""),
            "control": {"id":"110019be-2492-4af1-8d8f-95bebd0185bf","controltype":"number","require":false,"textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "4c4d2d18-b751-47d1-becc-1c877795b964",
            "labelCode": "MomInventoryId.MomInventoryId_MomActualMaxTemp",
            "code": "MomActualMaxTemp",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4c4d2d18-b751-47d1-becc-1c877795b964", this.lang, "实际最高温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4c4d2d18-b751-47d1-becc-1c877795b964/placeHolder", this.lang, ""),
            "control": {"id":"4c4d2d18-b751-47d1-becc-1c877795b964","controltype":"number","require":false,"textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "effaf34b-23c1-4f16-ab83-2f374b68e5a2",
            "labelCode": "MomInventoryId.MomInventoryId_MomReachTempTime",
            "code": "MomReachTempTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/effaf34b-23c1-4f16-ab83-2f374b68e5a2", this.lang, "达到温度时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/effaf34b-23c1-4f16-ab83-2f374b68e5a2/placeHolder", this.lang, ""),
            "control": {"id":"effaf34b-23c1-4f16-ab83-2f374b68e5a2","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomReachTempTime","endFieldCode":"MomReachTempTime"}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "7b7e053a-4909-46c0-af40-f50b5fab13e8",
            "labelCode": "MomHJGLId.MomHJGLId_MomDryingMachineName",
            "code": "MomDryingMachineName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7b7e053a-4909-46c0-af40-f50b5fab13e8", this.lang, "烘机名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7b7e053a-4909-46c0-af40-f50b5fab13e8/placeHolder", this.lang, ""),
            "control": {"id":"7b7e053a-4909-46c0-af40-f50b5fab13e8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35d9b771-ad36-403f-9ca4-b303861c6f11",
            "labelCode": "MomInventoryId.MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark",
            "code": "MomMark(MomMaterialId)(MomlnOrOutBoundId)",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35d9b771-ad36-403f-9ca4-b303861c6f11", this.lang, "牌号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35d9b771-ad36-403f-9ca4-b303861c6f11/placeHolder", this.lang, ""),
            "control": {"id":"35d9b771-ad36-403f-9ca4-b303861c6f11","controltype":"text","require":false}
        },
        {
            "id": "de62522c-64b2-4cd4-8fa0-abb72dbdcbde",
            "labelCode": "MomInventoryId.MomInventoryId_MomInspectionCode",
            "code": "MomInspectionCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/de62522c-64b2-4cd4-8fa0-abb72dbdcbde", this.lang, "检验编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/de62522c-64b2-4cd4-8fa0-abb72dbdcbde/placeHolder", this.lang, ""),
            "control": {"id":"de62522c-64b2-4cd4-8fa0-abb72dbdcbde","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d9d3c7fe-746d-4d24-b8ca-657db4f0e21c",
            "labelCode": "MomInventoryId.MomInventoryId_MomEndBakingTime",
            "code": "MomEndBakingTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d9d3c7fe-746d-4d24-b8ca-657db4f0e21c", this.lang, "完成烘焙时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d9d3c7fe-746d-4d24-b8ca-657db4f0e21c/placeHolder", this.lang, ""),
            "control": {"id":"d9d3c7fe-746d-4d24-b8ca-657db4f0e21c","controltype":"date","require":false,"format":"yyyy-MM-dd","returnFormat":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomInventoryId.MomInventoryId_MomEndBakingTime","endFieldCode":"MomInventoryId.MomInventoryId_MomEndBakingTime"}
        }]
                
                
}