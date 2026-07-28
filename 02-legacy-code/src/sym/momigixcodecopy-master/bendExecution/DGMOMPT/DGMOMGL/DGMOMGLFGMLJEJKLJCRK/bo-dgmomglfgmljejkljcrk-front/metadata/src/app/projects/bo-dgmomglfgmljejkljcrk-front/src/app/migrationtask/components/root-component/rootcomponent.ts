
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
import { DGMOMGLWJLJYKMXRepository } from '../../models/dgmomglwjljykmxrepository';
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
import { DGMOMGLWJLJYKMXProxy } from '../../models/dgmomglwjljykmxproxy';

@Component({
    selector: 'app-rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLWJLJYKMXRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '8c6f65ff-f6f0-4e06-9e27-872b95abcc6d' },
        DGMOMGLWJLJYKMXProxy,
        DGMOMGLWJLJYKMXRepository,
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
        { provide: FORM_ID, useValue: "3812a289-7f3f-4cf1-8e09-2ab7f3a82243" },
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
        'button-add': false,
        'button-edit': false,
        'button-view': false,
        'button-delete': false,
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
            "id": "61a35e50-78c5-4989-9571-c61b67447006",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/61a35e50-78c5-4989-9571-c61b67447006", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/61a35e50-78c5-4989-9571-c61b67447006/placeHolder", this.lang, ""),
            "control": {"id":"61a35e50-78c5-4989-9571-c61b67447006","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9/placeHolder", this.lang, ""),
            "control": {"id":"9dab7b7d-3cde-4c3c-b981-b5095fb6bbc9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "5d20bc03-3179-4999-a039-2aa2592da6b7",
            "labelCode": "MomTaskId",
            "code": "MomTaskId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5d20bc03-3179-4999-a039-2aa2592da6b7", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5d20bc03-3179-4999-a039-2aa2592da6b7/placeHolder", this.lang, ""),
            "control": {"id":"5d20bc03-3179-4999-a039-2aa2592da6b7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35de9fa4-3420-439d-bfb4-290dc71080a0",
            "labelCode": "MomWarehouseId.MomWarehouseId",
            "code": "MomWarehouseId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35de9fa4-3420-439d-bfb4-290dc71080a0", this.lang, "入库仓库id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35de9fa4-3420-439d-bfb4-290dc71080a0/placeHolder", this.lang, ""),
            "control": {"id":"35de9fa4-3420-439d-bfb4-290dc71080a0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "723f49d8-939c-447f-988b-cc131bf069ee",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/723f49d8-939c-447f-988b-cc131bf069ee", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/723f49d8-939c-447f-988b-cc131bf069ee/placeHolder", this.lang, ""),
            "control": {"id":"723f49d8-939c-447f-988b-cc131bf069ee","controltype":"text","require":false,"className":""}
        },
        {
            "id": "495e6b81-e813-4292-bd01-ed256143f686",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/495e6b81-e813-4292-bd01-ed256143f686", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/495e6b81-e813-4292-bd01-ed256143f686/placeHolder", this.lang, ""),
            "control": {"id":"495e6b81-e813-4292-bd01-ed256143f686","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dbf61d05-db22-4507-a593-333e90738319",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dbf61d05-db22-4507-a593-333e90738319", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dbf61d05-db22-4507-a593-333e90738319/placeHolder", this.lang, ""),
            "control": {"id":"dbf61d05-db22-4507-a593-333e90738319","controltype":"text","require":false,"className":""}
        },
        {
            "id": "437125c6-729c-46e7-9766-b303b8ad7aab",
            "labelCode": "MomProductionPlan.MomProductionPlan",
            "code": "MomProductionPlan",
            "name": this.langService.transform("QueryScheme/query-scheme-1/437125c6-729c-46e7-9766-b303b8ad7aab", this.lang, "生产计划id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/437125c6-729c-46e7-9766-b303b8ad7aab/placeHolder", this.lang, ""),
            "control": {"id":"437125c6-729c-46e7-9766-b303b8ad7aab","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4/placeHolder", this.lang, ""),
            "control": {"id":"b20ac1dc-2eef-40c2-a5f6-ee694e0dc3b4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d19acfa5-8748-413c-ad70-1fd4620c2cc5", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d19acfa5-8748-413c-ad70-1fd4620c2cc5/placeHolder", this.lang, ""),
            "control": {"id":"d19acfa5-8748-413c-ad70-1fd4620c2cc5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dcb0154a-acff-4de8-be07-9a599a9bf7ad", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dcb0154a-acff-4de8-be07-9a599a9bf7ad/placeHolder", this.lang, ""),
            "control": {"id":"dcb0154a-acff-4de8-be07-9a599a9bf7ad","controltype":"text","require":false,"className":""}
        },
        {
            "id": "b0ead1e0-9732-4d33-bb69-603d09333710",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b0ead1e0-9732-4d33-bb69-603d09333710", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b0ead1e0-9732-4d33-bb69-603d09333710/placeHolder", this.lang, ""),
            "control": {"id":"b0ead1e0-9732-4d33-bb69-603d09333710","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7f9332da-b9aa-4645-955b-c39777302ed9",
            "labelCode": "MomPartList.MomPartList",
            "code": "MomPartList",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7f9332da-b9aa-4645-955b-c39777302ed9", this.lang, "零件清单id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7f9332da-b9aa-4645-955b-c39777302ed9/placeHolder", this.lang, ""),
            "control": {"id":"7f9332da-b9aa-4645-955b-c39777302ed9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0289d428-e4f8-4b91-b2f9-f93d67de4593",
            "labelCode": "MomPartList.MomPartList_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0289d428-e4f8-4b91-b2f9-f93d67de4593", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0289d428-e4f8-4b91-b2f9-f93d67de4593/placeHolder", this.lang, ""),
            "control": {"id":"0289d428-e4f8-4b91-b2f9-f93d67de4593","controltype":"text","require":false,"className":""}
        },
        {
            "id": "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("QueryScheme/query-scheme-1/340770d4-1afc-4a38-887f-3aa8adfe7e6b", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/340770d4-1afc-4a38-887f-3aa8adfe7e6b/placeHolder", this.lang, ""),
            "control": {"id":"340770d4-1afc-4a38-887f-3aa8adfe7e6b","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "7f944fdc-0a43-4d95-8753-b6a6598b8634",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7f944fdc-0a43-4d95-8753-b6a6598b8634", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7f944fdc-0a43-4d95-8753-b6a6598b8634/placeHolder", this.lang, ""),
            "control": {"id":"7f944fdc-0a43-4d95-8753-b6a6598b8634","controltype":"text","require":false,"className":""}
        },
        {
            "id": "418565d3-b679-48ed-b410-6a7680a9d6cb",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/418565d3-b679-48ed-b410-6a7680a9d6cb", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/418565d3-b679-48ed-b410-6a7680a9d6cb/placeHolder", this.lang, ""),
            "control": {"id":"418565d3-b679-48ed-b410-6a7680a9d6cb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a8394161-b365-47f2-ba68-9831fb20a5c1",
            "labelCode": "MomPartList.MomPartList_Qty",
            "code": "Qty",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a8394161-b365-47f2-ba68-9831fb20a5c1", this.lang, "数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a8394161-b365-47f2-ba68-9831fb20a5c1/placeHolder", this.lang, ""),
            "control": {"id":"a8394161-b365-47f2-ba68-9831fb20a5c1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "4925a540-4df4-41f2-9696-504985a69eef",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4925a540-4df4-41f2-9696-504985a69eef", this.lang, "材料"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4925a540-4df4-41f2-9696-504985a69eef/placeHolder", this.lang, ""),
            "control": {"id":"4925a540-4df4-41f2-9696-504985a69eef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "13bc01b4-35a5-413e-af6f-9f611fd51fde",
            "labelCode": "MomPartList.MomPartList_SingleWeight",
            "code": "SingleWeight",
            "name": this.langService.transform("QueryScheme/query-scheme-1/13bc01b4-35a5-413e-af6f-9f611fd51fde", this.lang, "单重"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/13bc01b4-35a5-413e-af6f-9f611fd51fde/placeHolder", this.lang, ""),
            "control": {"id":"13bc01b4-35a5-413e-af6f-9f611fd51fde","controltype":"text","require":false,"className":""}
        },
        {
            "id": "963ce1cd-e43f-4166-93a5-781e9a578eb9",
            "labelCode": "MomPartList.MomPartList_SumWeight",
            "code": "SumWeight",
            "name": this.langService.transform("QueryScheme/query-scheme-1/963ce1cd-e43f-4166-93a5-781e9a578eb9", this.lang, "总重"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/963ce1cd-e43f-4166-93a5-781e9a578eb9/placeHolder", this.lang, ""),
            "control": {"id":"963ce1cd-e43f-4166-93a5-781e9a578eb9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2689d861-4b1a-4ec6-822c-fa7532a3fbf9",
            "labelCode": "MomPartList.MomPartList_Diameter",
            "code": "Diameter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2689d861-4b1a-4ec6-822c-fa7532a3fbf9", this.lang, "直径"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2689d861-4b1a-4ec6-822c-fa7532a3fbf9/placeHolder", this.lang, ""),
            "control": {"id":"2689d861-4b1a-4ec6-822c-fa7532a3fbf9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bbdd0762-e2a3-4e4c-a50f-7368b5a99da7",
            "labelCode": "MomPartList.MomPartList_WallThick",
            "code": "WallThick",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bbdd0762-e2a3-4e4c-a50f-7368b5a99da7", this.lang, "壁厚"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bbdd0762-e2a3-4e4c-a50f-7368b5a99da7/placeHolder", this.lang, ""),
            "control": {"id":"bbdd0762-e2a3-4e4c-a50f-7368b5a99da7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "36968b9e-04ed-48b9-87a8-84c61210d327",
            "labelCode": "MomPartList.MomPartList_Len",
            "code": "Len",
            "name": this.langService.transform("QueryScheme/query-scheme-1/36968b9e-04ed-48b9-87a8-84c61210d327", this.lang, "长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/36968b9e-04ed-48b9-87a8-84c61210d327/placeHolder", this.lang, ""),
            "control": {"id":"36968b9e-04ed-48b9-87a8-84c61210d327","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d96ed2df-33c6-4c9f-b494-c922e8cb74bc",
            "labelCode": "MomPartList.MomPartList_Width",
            "code": "Width",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d96ed2df-33c6-4c9f-b494-c922e8cb74bc", this.lang, "宽度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d96ed2df-33c6-4c9f-b494-c922e8cb74bc/placeHolder", this.lang, ""),
            "control": {"id":"d96ed2df-33c6-4c9f-b494-c922e8cb74bc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "328fc26a-c641-4247-b052-e4bf23d17439",
            "labelCode": "MomPartList.MomPartList_Height",
            "code": "Height",
            "name": this.langService.transform("QueryScheme/query-scheme-1/328fc26a-c641-4247-b052-e4bf23d17439", this.lang, "高度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/328fc26a-c641-4247-b052-e4bf23d17439/placeHolder", this.lang, ""),
            "control": {"id":"328fc26a-c641-4247-b052-e4bf23d17439","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5efb75c5-40f7-4ed4-986d-3e7f1edfbf08",
            "labelCode": "MomPartList.MomPartList_Thick",
            "code": "Thick",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5efb75c5-40f7-4ed4-986d-3e7f1edfbf08", this.lang, "厚度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5efb75c5-40f7-4ed4-986d-3e7f1edfbf08/placeHolder", this.lang, ""),
            "control": {"id":"5efb75c5-40f7-4ed4-986d-3e7f1edfbf08","controltype":"text","require":false,"className":""}
        },
        {
            "id": "48c48275-ee79-44bc-8a73-d58c3d446fe3",
            "labelCode": "MomPartList.MomPartList_BlankSize",
            "code": "BlankSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/48c48275-ee79-44bc-8a73-d58c3d446fe3", this.lang, "下料尺寸"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/48c48275-ee79-44bc-8a73-d58c3d446fe3/placeHolder", this.lang, ""),
            "control": {"id":"48c48275-ee79-44bc-8a73-d58c3d446fe3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c47a8b5d-62a7-43a8-9f5e-77b8c443a105",
            "labelCode": "MomPartList.MomPartList_RouteLine",
            "code": "RouteLine",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c47a8b5d-62a7-43a8-9f5e-77b8c443a105", this.lang, "工艺路线"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c47a8b5d-62a7-43a8-9f5e-77b8c443a105/placeHolder", this.lang, ""),
            "control": {"id":"c47a8b5d-62a7-43a8-9f5e-77b8c443a105","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e565cccf-9116-4b7a-af72-863a56163109",
            "labelCode": "MomPartList.MomPartList_PlmGuige",
            "code": "PlmGuige",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e565cccf-9116-4b7a-af72-863a56163109", this.lang, "PLM零件规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e565cccf-9116-4b7a-af72-863a56163109/placeHolder", this.lang, ""),
            "control": {"id":"e565cccf-9116-4b7a-af72-863a56163109","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2da1b11c-a8fd-42e9-acd9-64dfa3dda119",
            "labelCode": "MomReservoirAreaOut.MomReservoirAreaOut",
            "code": "MomReservoirAreaOut",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2da1b11c-a8fd-42e9-acd9-64dfa3dda119", this.lang, "移出库区"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2da1b11c-a8fd-42e9-acd9-64dfa3dda119/placeHolder", this.lang, ""),
            "control": {"id":"2da1b11c-a8fd-42e9-acd9-64dfa3dda119","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c5aaae90-b082-495e-bebc-31c4552bc643",
            "labelCode": "MomReservoirAreaOut.MomReservoirAreaOut_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c5aaae90-b082-495e-bebc-31c4552bc643", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c5aaae90-b082-495e-bebc-31c4552bc643/placeHolder", this.lang, ""),
            "control": {"id":"c5aaae90-b082-495e-bebc-31c4552bc643","controltype":"text","require":false,"className":""}
        },
        {
            "id": "544db75f-1a0e-478f-b08e-c3f280d82870",
            "labelCode": "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/544db75f-1a0e-478f-b08e-c3f280d82870", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/544db75f-1a0e-478f-b08e-c3f280d82870/placeHolder", this.lang, ""),
            "control": {"id":"544db75f-1a0e-478f-b08e-c3f280d82870","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c696c85a-f1f5-47e2-8ec1-f35132de3f20",
            "labelCode": "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c696c85a-f1f5-47e2-8ec1-f35132de3f20", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c696c85a-f1f5-47e2-8ec1-f35132de3f20/placeHolder", this.lang, ""),
            "control": {"id":"c696c85a-f1f5-47e2-8ec1-f35132de3f20","controltype":"text","require":false,"className":""}
        },
        {
            "id": "65df3767-dddd-4a26-8e4c-e6dc6559efcc",
            "labelCode": "MomReservoirAreaIn.MomReservoirAreaIn",
            "code": "MomReservoirAreaIn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/65df3767-dddd-4a26-8e4c-e6dc6559efcc", this.lang, "移入库区"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/65df3767-dddd-4a26-8e4c-e6dc6559efcc/placeHolder", this.lang, ""),
            "control": {"id":"65df3767-dddd-4a26-8e4c-e6dc6559efcc","controltype":"text","require":false,"className":""}
        },
        {
            "id": "473ed55d-d8e4-4813-9090-03ae680f1985",
            "labelCode": "MomReservoirAreaIn.MomReservoirAreaIn_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/473ed55d-d8e4-4813-9090-03ae680f1985", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/473ed55d-d8e4-4813-9090-03ae680f1985/placeHolder", this.lang, ""),
            "control": {"id":"473ed55d-d8e4-4813-9090-03ae680f1985","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f",
            "labelCode": "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f/placeHolder", this.lang, ""),
            "control": {"id":"a8dad8ed-ef42-4a66-a5ff-e4a27ef6e95f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "81ea9da8-5b69-4083-bf38-ceda856c1b07",
            "labelCode": "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/81ea9da8-5b69-4083-bf38-ceda856c1b07", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/81ea9da8-5b69-4083-bf38-ceda856c1b07/placeHolder", this.lang, ""),
            "control": {"id":"81ea9da8-5b69-4083-bf38-ceda856c1b07","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5d145e2f-0b19-439a-b802-21bca6bb5a19",
            "labelCode": "MomGoodsAllocationOut.MomGoodsAllocationOut",
            "code": "MomGoodsAllocationOut",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5d145e2f-0b19-439a-b802-21bca6bb5a19", this.lang, "移出货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5d145e2f-0b19-439a-b802-21bca6bb5a19/placeHolder", this.lang, ""),
            "control": {"id":"5d145e2f-0b19-439a-b802-21bca6bb5a19","controltype":"text","require":false,"className":""}
        },
        {
            "id": "892f5b7d-be44-4cb8-ba85-4ad7220604a5",
            "labelCode": "MomGoodsAllocationOut.MomGoodsAllocationOut_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/892f5b7d-be44-4cb8-ba85-4ad7220604a5", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/892f5b7d-be44-4cb8-ba85-4ad7220604a5/placeHolder", this.lang, ""),
            "control": {"id":"892f5b7d-be44-4cb8-ba85-4ad7220604a5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "09fd900b-181e-4255-a590-6a2458fa52d2",
            "labelCode": "MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/09fd900b-181e-4255-a590-6a2458fa52d2", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/09fd900b-181e-4255-a590-6a2458fa52d2/placeHolder", this.lang, ""),
            "control": {"id":"09fd900b-181e-4255-a590-6a2458fa52d2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "995083d5-db65-457b-ad76-63aefcc5e56b",
            "labelCode": "MomGoodsAllocationIn.MomGoodsAllocationIn",
            "code": "MomGoodsAllocationIn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/995083d5-db65-457b-ad76-63aefcc5e56b", this.lang, "移入货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/995083d5-db65-457b-ad76-63aefcc5e56b/placeHolder", this.lang, ""),
            "control": {"id":"995083d5-db65-457b-ad76-63aefcc5e56b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "66474a93-9b54-459b-81fc-a3756ca35618",
            "labelCode": "MomGoodsAllocationIn.MomGoodsAllocationIn_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/66474a93-9b54-459b-81fc-a3756ca35618", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/66474a93-9b54-459b-81fc-a3756ca35618/placeHolder", this.lang, ""),
            "control": {"id":"66474a93-9b54-459b-81fc-a3756ca35618","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e2863d81-b30b-4c8f-b28e-fe4184fdea1d",
            "labelCode": "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e2863d81-b30b-4c8f-b28e-fe4184fdea1d", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e2863d81-b30b-4c8f-b28e-fe4184fdea1d/placeHolder", this.lang, ""),
            "control": {"id":"e2863d81-b30b-4c8f-b28e-fe4184fdea1d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a6fa816f-33ed-4a51-92db-956f2609cd7a",
            "labelCode": "MomBoxNoOut",
            "code": "MomBoxNoOut",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a6fa816f-33ed-4a51-92db-956f2609cd7a", this.lang, "移出箱号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a6fa816f-33ed-4a51-92db-956f2609cd7a/placeHolder", this.lang, ""),
            "control": {"id":"a6fa816f-33ed-4a51-92db-956f2609cd7a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c6ccf413-d852-46b2-ba93-b86c3f9c0d41",
            "labelCode": "MomBoxNoIn",
            "code": "MomBoxNoIn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c6ccf413-d852-46b2-ba93-b86c3f9c0d41", this.lang, "移入箱号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c6ccf413-d852-46b2-ba93-b86c3f9c0d41/placeHolder", this.lang, ""),
            "control": {"id":"c6ccf413-d852-46b2-ba93-b86c3f9c0d41","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb",
            "labelCode": "MomDataTime",
            "code": "MomDataTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb", this.lang, "移库时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb/placeHolder", this.lang, ""),
            "control": {"id":"cb7be4a9-a84c-44bc-a1cc-ef26c96ddccb","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDataTime","endFieldCode":"MomDataTime"}
        },
        {
            "id": "6af243b8-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"6af243b8-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6af243b8-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"6af243b8-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "6af243b8-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"6af243b8-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6af243b8-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6af243b8-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"6af243b8-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "32a9a412-2e6e-47ad-ae68-1dc45773f95f",
            "labelCode": "MomHandledBy.MomHandledBy",
            "code": "MomHandledBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/32a9a412-2e6e-47ad-ae68-1dc45773f95f", this.lang, "操作人员"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/32a9a412-2e6e-47ad-ae68-1dc45773f95f/placeHolder", this.lang, ""),
            "control": {"id":"32a9a412-2e6e-47ad-ae68-1dc45773f95f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ee460f34-f3a2-45fb-95f2-58dfececa514",
            "labelCode": "MomHandledBy.MomHandledBy_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ee460f34-f3a2-45fb-95f2-58dfececa514", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ee460f34-f3a2-45fb-95f2-58dfececa514/placeHolder", this.lang, ""),
            "control": {"id":"ee460f34-f3a2-45fb-95f2-58dfececa514","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
            "labelCode": "MomHandledBy.MomHandledBy_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a8952ba5-96ab-47d2-bbb4-abaa48908d90", this.lang, "操作人员"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a8952ba5-96ab-47d2-bbb4-abaa48908d90/placeHolder", this.lang, ""),
            "control": {"id":"a8952ba5-96ab-47d2-bbb4-abaa48908d90","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "931d2f1e-9218-460e-b6bf-b36368aba5ad",
            "labelCode": "MomHandledBy.MomHandledBy_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/931d2f1e-9218-460e-b6bf-b36368aba5ad", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/931d2f1e-9218-460e-b6bf-b36368aba5ad/placeHolder", this.lang, ""),
            "control": {"id":"931d2f1e-9218-460e-b6bf-b36368aba5ad","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9d5f250b-a5f7-421b-9097-92311ac9fd90",
            "labelCode": "MoveNumber",
            "code": "MoveNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9d5f250b-a5f7-421b-9097-92311ac9fd90", this.lang, "移库数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9d5f250b-a5f7-421b-9097-92311ac9fd90/placeHolder", this.lang, ""),
            "control": {"id":"9d5f250b-a5f7-421b-9097-92311ac9fd90","controltype":"number","require":false,"className":"","textAlign":"left","precision":2,"isBigNumber":false}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "5d20bc03-3179-4999-a039-2aa2592da6b7",
            "labelCode": "MomTaskId",
            "code": "MomTaskId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5d20bc03-3179-4999-a039-2aa2592da6b7", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5d20bc03-3179-4999-a039-2aa2592da6b7/placeHolder", this.lang, ""),
            "control": {"id":"5d20bc03-3179-4999-a039-2aa2592da6b7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d19acfa5-8748-413c-ad70-1fd4620c2cc5",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d19acfa5-8748-413c-ad70-1fd4620c2cc5", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d19acfa5-8748-413c-ad70-1fd4620c2cc5/placeHolder", this.lang, ""),
            "control": {"id":"d19acfa5-8748-413c-ad70-1fd4620c2cc5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dcb0154a-acff-4de8-be07-9a599a9bf7ad",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dcb0154a-acff-4de8-be07-9a599a9bf7ad", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dcb0154a-acff-4de8-be07-9a599a9bf7ad/placeHolder", this.lang, ""),
            "control": {"id":"dcb0154a-acff-4de8-be07-9a599a9bf7ad","controltype":"text","require":false,"className":""}
        },
        {
            "id": "340770d4-1afc-4a38-887f-3aa8adfe7e6b",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("QueryScheme/query-scheme-1/340770d4-1afc-4a38-887f-3aa8adfe7e6b", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/340770d4-1afc-4a38-887f-3aa8adfe7e6b/placeHolder", this.lang, ""),
            "control": {"id":"340770d4-1afc-4a38-887f-3aa8adfe7e6b","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "7f944fdc-0a43-4d95-8753-b6a6598b8634",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7f944fdc-0a43-4d95-8753-b6a6598b8634", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7f944fdc-0a43-4d95-8753-b6a6598b8634/placeHolder", this.lang, ""),
            "control": {"id":"7f944fdc-0a43-4d95-8753-b6a6598b8634","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a8952ba5-96ab-47d2-bbb4-abaa48908d90",
            "labelCode": "MomHandledBy.MomHandledBy_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a8952ba5-96ab-47d2-bbb4-abaa48908d90", this.lang, "操作人员"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a8952ba5-96ab-47d2-bbb4-abaa48908d90/placeHolder", this.lang, ""),
            "control": {"id":"a8952ba5-96ab-47d2-bbb4-abaa48908d90","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "495e6b81-e813-4292-bd01-ed256143f686",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/495e6b81-e813-4292-bd01-ed256143f686", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/495e6b81-e813-4292-bd01-ed256143f686/placeHolder", this.lang, ""),
            "control": {"id":"495e6b81-e813-4292-bd01-ed256143f686","controltype":"text","require":false,"className":""}
        }]
                
                
}