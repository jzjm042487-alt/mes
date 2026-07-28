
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
        { provide: FORM_METADATA_ID_TOKEN, useValue: 'ae979238-3420-4632-b54c-7286c10e55d9' },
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
        { provide: FORM_ID, useValue: "70251d4f-dad5-423c-b06c-2ce30fd32d06" },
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
            "id": "113ff365-88f5-4e2b-86ee-b62323a0de6d",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/113ff365-88f5-4e2b-86ee-b62323a0de6d", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/113ff365-88f5-4e2b-86ee-b62323a0de6d/placeHolder", this.lang, ""),
            "control": {"id":"113ff365-88f5-4e2b-86ee-b62323a0de6d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "022fcab7-1948-42a9-867a-fb6d000b3def",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/022fcab7-1948-42a9-867a-fb6d000b3def", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/022fcab7-1948-42a9-867a-fb6d000b3def/placeHolder", this.lang, ""),
            "control": {"id":"022fcab7-1948-42a9-867a-fb6d000b3def","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "76b780bf-79c4-4fac-a03e-bb0e72d52cc0",
            "labelCode": "MomTaskId",
            "code": "MomTaskId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/76b780bf-79c4-4fac-a03e-bb0e72d52cc0", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/76b780bf-79c4-4fac-a03e-bb0e72d52cc0/placeHolder", this.lang, ""),
            "control": {"id":"76b780bf-79c4-4fac-a03e-bb0e72d52cc0","controltype":"text","require":false,"className":""}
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
            "id": "dba6f8c2-cbdf-4f68-815f-dafbf9f6614a",
            "labelCode": "MomWarehouseId.MomWarehouseId_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dba6f8c2-cbdf-4f68-815f-dafbf9f6614a", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dba6f8c2-cbdf-4f68-815f-dafbf9f6614a/placeHolder", this.lang, ""),
            "control": {"id":"dba6f8c2-cbdf-4f68-815f-dafbf9f6614a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e0252b04-9203-417e-8243-a0c2505479e5",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0252b04-9203-417e-8243-a0c2505479e5", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0252b04-9203-417e-8243-a0c2505479e5/placeHolder", this.lang, ""),
            "control": {"id":"e0252b04-9203-417e-8243-a0c2505479e5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "2b6f8cd4-c3a2-4f5b-b276-4c798ea0b7cf",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseCode",
            "code": "MomWarehouseCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/2b6f8cd4-c3a2-4f5b-b276-4c798ea0b7cf", this.lang, "仓库编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/2b6f8cd4-c3a2-4f5b-b276-4c798ea0b7cf/placeHolder", this.lang, ""),
            "control": {"id":"2b6f8cd4-c3a2-4f5b-b276-4c798ea0b7cf","controltype":"text","require":false,"className":""}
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
            "id": "ff0636bd-87c9-43dd-9794-45f7e82cdd06",
            "labelCode": "MomProductionPlan.MomProductionPlan_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ff0636bd-87c9-43dd-9794-45f7e82cdd06", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ff0636bd-87c9-43dd-9794-45f7e82cdd06/placeHolder", this.lang, ""),
            "control": {"id":"ff0636bd-87c9-43dd-9794-45f7e82cdd06","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9e6bd70e-fa12-40c4-a0e0-19659843dd5b",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9e6bd70e-fa12-40c4-a0e0-19659843dd5b", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9e6bd70e-fa12-40c4-a0e0-19659843dd5b/placeHolder", this.lang, ""),
            "control": {"id":"9e6bd70e-fa12-40c4-a0e0-19659843dd5b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "517829cb-2a03-4c1e-b9f9-46a366c6511a",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/517829cb-2a03-4c1e-b9f9-46a366c6511a", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/517829cb-2a03-4c1e-b9f9-46a366c6511a/placeHolder", this.lang, ""),
            "control": {"id":"517829cb-2a03-4c1e-b9f9-46a366c6511a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fae0a322-4565-47f1-9816-856ad84c464e",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingName",
            "code": "momPartsDrawingName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fae0a322-4565-47f1-9816-856ad84c464e", this.lang, "部件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fae0a322-4565-47f1-9816-856ad84c464e/placeHolder", this.lang, ""),
            "control": {"id":"fae0a322-4565-47f1-9816-856ad84c464e","controltype":"text","require":false,"className":""}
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
            "id": "b17c4b42-dfce-4cf4-a4d7-94a5edb2cf86",
            "labelCode": "MomPartList.MomPartList_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b17c4b42-dfce-4cf4-a4d7-94a5edb2cf86", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b17c4b42-dfce-4cf4-a4d7-94a5edb2cf86/placeHolder", this.lang, ""),
            "control": {"id":"b17c4b42-dfce-4cf4-a4d7-94a5edb2cf86","controltype":"text","require":false,"className":""}
        },
        {
            "id": "88ccb60c-b51b-4ca0-a90b-9347b4d66c63",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("QueryScheme/query-scheme-1/88ccb60c-b51b-4ca0-a90b-9347b4d66c63", this.lang, "图号(零件图)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/88ccb60c-b51b-4ca0-a90b-9347b4d66c63/placeHolder", this.lang, ""),
            "control": {"id":"88ccb60c-b51b-4ca0-a90b-9347b4d66c63","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fe8b1727-102e-410a-b7c4-1fd6de72aafb",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fe8b1727-102e-410a-b7c4-1fd6de72aafb", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fe8b1727-102e-410a-b7c4-1fd6de72aafb/placeHolder", this.lang, ""),
            "control": {"id":"fe8b1727-102e-410a-b7c4-1fd6de72aafb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "a3f5de54-8ca4-47b7-ba7e-bb54b5a18a31",
            "labelCode": "MomPartList.MomPartList_CompName",
            "code": "CompName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a3f5de54-8ca4-47b7-ba7e-bb54b5a18a31", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a3f5de54-8ca4-47b7-ba7e-bb54b5a18a31/placeHolder", this.lang, ""),
            "control": {"id":"a3f5de54-8ca4-47b7-ba7e-bb54b5a18a31","controltype":"text","require":false,"className":""}
        },
        {
            "id": "86ae2e68-98d8-4abf-8340-63238fadcd11",
            "labelCode": "MomPartList.MomPartList_Qty",
            "code": "Qty",
            "name": this.langService.transform("QueryScheme/query-scheme-1/86ae2e68-98d8-4abf-8340-63238fadcd11", this.lang, "数量"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/86ae2e68-98d8-4abf-8340-63238fadcd11/placeHolder", this.lang, ""),
            "control": {"id":"86ae2e68-98d8-4abf-8340-63238fadcd11","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6fbfef97-e918-498f-ada3-7cd5bd3b4abb",
            "labelCode": "MomPartList.MomPartList_Mrl",
            "code": "Mrl",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6fbfef97-e918-498f-ada3-7cd5bd3b4abb", this.lang, "材料"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6fbfef97-e918-498f-ada3-7cd5bd3b4abb/placeHolder", this.lang, ""),
            "control": {"id":"6fbfef97-e918-498f-ada3-7cd5bd3b4abb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "410bbc35-42ac-465b-9258-2486973e07b3",
            "labelCode": "MomPartList.MomPartList_SingleWeight",
            "code": "SingleWeight",
            "name": this.langService.transform("QueryScheme/query-scheme-1/410bbc35-42ac-465b-9258-2486973e07b3", this.lang, "单重"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/410bbc35-42ac-465b-9258-2486973e07b3/placeHolder", this.lang, ""),
            "control": {"id":"410bbc35-42ac-465b-9258-2486973e07b3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "25a87f38-1186-40a9-82f9-8733152c68f0",
            "labelCode": "MomPartList.MomPartList_SumWeight",
            "code": "SumWeight",
            "name": this.langService.transform("QueryScheme/query-scheme-1/25a87f38-1186-40a9-82f9-8733152c68f0", this.lang, "总重"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/25a87f38-1186-40a9-82f9-8733152c68f0/placeHolder", this.lang, ""),
            "control": {"id":"25a87f38-1186-40a9-82f9-8733152c68f0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1dd4d820-9384-476c-8deb-8430863fd623",
            "labelCode": "MomPartList.MomPartList_Diameter",
            "code": "Diameter",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1dd4d820-9384-476c-8deb-8430863fd623", this.lang, "直径"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1dd4d820-9384-476c-8deb-8430863fd623/placeHolder", this.lang, ""),
            "control": {"id":"1dd4d820-9384-476c-8deb-8430863fd623","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c2af96ab-b719-4bb0-80d3-d1001e738a1d",
            "labelCode": "MomPartList.MomPartList_WallThick",
            "code": "WallThick",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c2af96ab-b719-4bb0-80d3-d1001e738a1d", this.lang, "壁厚"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c2af96ab-b719-4bb0-80d3-d1001e738a1d/placeHolder", this.lang, ""),
            "control": {"id":"c2af96ab-b719-4bb0-80d3-d1001e738a1d","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d58d56c0-72f5-4846-94fd-68b6cab0de7c",
            "labelCode": "MomPartList.MomPartList_Len",
            "code": "Len",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d58d56c0-72f5-4846-94fd-68b6cab0de7c", this.lang, "长度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d58d56c0-72f5-4846-94fd-68b6cab0de7c/placeHolder", this.lang, ""),
            "control": {"id":"d58d56c0-72f5-4846-94fd-68b6cab0de7c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "819eb9c2-430e-4d09-9342-59c28b2c4523",
            "labelCode": "MomPartList.MomPartList_Width",
            "code": "Width",
            "name": this.langService.transform("QueryScheme/query-scheme-1/819eb9c2-430e-4d09-9342-59c28b2c4523", this.lang, "宽度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/819eb9c2-430e-4d09-9342-59c28b2c4523/placeHolder", this.lang, ""),
            "control": {"id":"819eb9c2-430e-4d09-9342-59c28b2c4523","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bec660b0-bbce-4d4d-830c-ce05ef5d3dc6",
            "labelCode": "MomPartList.MomPartList_Height",
            "code": "Height",
            "name": this.langService.transform("QueryScheme/query-scheme-1/bec660b0-bbce-4d4d-830c-ce05ef5d3dc6", this.lang, "高度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/bec660b0-bbce-4d4d-830c-ce05ef5d3dc6/placeHolder", this.lang, ""),
            "control": {"id":"bec660b0-bbce-4d4d-830c-ce05ef5d3dc6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "479e46d6-6ce6-453f-9681-af6feb491aab",
            "labelCode": "MomPartList.MomPartList_Thick",
            "code": "Thick",
            "name": this.langService.transform("QueryScheme/query-scheme-1/479e46d6-6ce6-453f-9681-af6feb491aab", this.lang, "厚度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/479e46d6-6ce6-453f-9681-af6feb491aab/placeHolder", this.lang, ""),
            "control": {"id":"479e46d6-6ce6-453f-9681-af6feb491aab","controltype":"text","require":false,"className":""}
        },
        {
            "id": "772a6a52-9d43-4a83-9934-617ea23c53f9",
            "labelCode": "MomPartList.MomPartList_BlankSize",
            "code": "BlankSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/772a6a52-9d43-4a83-9934-617ea23c53f9", this.lang, "下料尺寸"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/772a6a52-9d43-4a83-9934-617ea23c53f9/placeHolder", this.lang, ""),
            "control": {"id":"772a6a52-9d43-4a83-9934-617ea23c53f9","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f9e49ac4-7fad-42cf-9f01-fb4eac71a86b",
            "labelCode": "MomPartList.MomPartList_RouteLine",
            "code": "RouteLine",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f9e49ac4-7fad-42cf-9f01-fb4eac71a86b", this.lang, "工艺路线"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f9e49ac4-7fad-42cf-9f01-fb4eac71a86b/placeHolder", this.lang, ""),
            "control": {"id":"f9e49ac4-7fad-42cf-9f01-fb4eac71a86b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "152a947a-a2e1-402a-9ea7-7abd5f74f2ed",
            "labelCode": "MomPartList.MomPartList_PlmGuige",
            "code": "PlmGuige",
            "name": this.langService.transform("QueryScheme/query-scheme-1/152a947a-a2e1-402a-9ea7-7abd5f74f2ed", this.lang, "PLM零件规格"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/152a947a-a2e1-402a-9ea7-7abd5f74f2ed/placeHolder", this.lang, ""),
            "control": {"id":"152a947a-a2e1-402a-9ea7-7abd5f74f2ed","controltype":"text","require":false,"className":""}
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
            "id": "92cc5682-6187-4740-981d-801e8d6a6b85",
            "labelCode": "MomReservoirAreaOut.MomReservoirAreaOut_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/92cc5682-6187-4740-981d-801e8d6a6b85", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/92cc5682-6187-4740-981d-801e8d6a6b85/placeHolder", this.lang, ""),
            "control": {"id":"92cc5682-6187-4740-981d-801e8d6a6b85","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9d9edfc4-c4b7-4b47-b9d9-80cf6354004e",
            "labelCode": "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9d9edfc4-c4b7-4b47-b9d9-80cf6354004e", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9d9edfc4-c4b7-4b47-b9d9-80cf6354004e/placeHolder", this.lang, ""),
            "control": {"id":"9d9edfc4-c4b7-4b47-b9d9-80cf6354004e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e478f7b3-5f67-483b-bbd4-a411db1226c8",
            "labelCode": "MomReservoirAreaOut.MomReservoirAreaOut_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e478f7b3-5f67-483b-bbd4-a411db1226c8", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e478f7b3-5f67-483b-bbd4-a411db1226c8/placeHolder", this.lang, ""),
            "control": {"id":"e478f7b3-5f67-483b-bbd4-a411db1226c8","controltype":"text","require":false,"className":""}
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
            "id": "43d04bc3-cd39-42cc-accf-4006bfba9b9c",
            "labelCode": "MomReservoirAreaIn.MomReservoirAreaIn_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/43d04bc3-cd39-42cc-accf-4006bfba9b9c", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/43d04bc3-cd39-42cc-accf-4006bfba9b9c/placeHolder", this.lang, ""),
            "control": {"id":"43d04bc3-cd39-42cc-accf-4006bfba9b9c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fcf65086-ed93-4c1b-bcd5-4f6b6d2a90b6",
            "labelCode": "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaName",
            "code": "MomReservoirAreaName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fcf65086-ed93-4c1b-bcd5-4f6b6d2a90b6", this.lang, "库区名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fcf65086-ed93-4c1b-bcd5-4f6b6d2a90b6/placeHolder", this.lang, ""),
            "control": {"id":"fcf65086-ed93-4c1b-bcd5-4f6b6d2a90b6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "53c2664d-7fe0-4880-aa0e-02ebe86ba64a",
            "labelCode": "MomReservoirAreaIn.MomReservoirAreaIn_MomReservoirAreaCode",
            "code": "MomReservoirAreaCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/53c2664d-7fe0-4880-aa0e-02ebe86ba64a", this.lang, "库区编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/53c2664d-7fe0-4880-aa0e-02ebe86ba64a/placeHolder", this.lang, ""),
            "control": {"id":"53c2664d-7fe0-4880-aa0e-02ebe86ba64a","controltype":"text","require":false,"className":""}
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
            "id": "1dff17f2-eb90-430c-86f5-96d8e8b6053b",
            "labelCode": "MomGoodsAllocationOut.MomGoodsAllocationOut_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1dff17f2-eb90-430c-86f5-96d8e8b6053b", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1dff17f2-eb90-430c-86f5-96d8e8b6053b/placeHolder", this.lang, ""),
            "control": {"id":"1dff17f2-eb90-430c-86f5-96d8e8b6053b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "560f0d4e-3d17-4bc5-a4ca-c835037c16bc",
            "labelCode": "MomGoodsAllocationOut.MomGoodsAllocationOut_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/560f0d4e-3d17-4bc5-a4ca-c835037c16bc", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/560f0d4e-3d17-4bc5-a4ca-c835037c16bc/placeHolder", this.lang, ""),
            "control": {"id":"560f0d4e-3d17-4bc5-a4ca-c835037c16bc","controltype":"text","require":false,"className":""}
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
            "id": "f5ddcf5d-3d85-44dd-937b-f90b74a1decd",
            "labelCode": "MomGoodsAllocationIn.MomGoodsAllocationIn_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f5ddcf5d-3d85-44dd-937b-f90b74a1decd", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f5ddcf5d-3d85-44dd-937b-f90b74a1decd/placeHolder", this.lang, ""),
            "control": {"id":"f5ddcf5d-3d85-44dd-937b-f90b74a1decd","controltype":"text","require":false,"className":""}
        },
        {
            "id": "dfcd8da0-d96a-4177-9585-6ac25040dbe7",
            "labelCode": "MomGoodsAllocationIn.MomGoodsAllocationIn_MomGoodsAllocation",
            "code": "MomGoodsAllocation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dfcd8da0-d96a-4177-9585-6ac25040dbe7", this.lang, "货位"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dfcd8da0-d96a-4177-9585-6ac25040dbe7/placeHolder", this.lang, ""),
            "control": {"id":"dfcd8da0-d96a-4177-9585-6ac25040dbe7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7c13dbc0-3dff-4d03-a67a-cd565905931f",
            "labelCode": "MomBoxNoOut",
            "code": "MomBoxNoOut",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7c13dbc0-3dff-4d03-a67a-cd565905931f", this.lang, "移出箱号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7c13dbc0-3dff-4d03-a67a-cd565905931f/placeHolder", this.lang, ""),
            "control": {"id":"7c13dbc0-3dff-4d03-a67a-cd565905931f","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8f9893a0-c03e-4f92-b77a-10088f5262ef",
            "labelCode": "MomBoxNoIn",
            "code": "MomBoxNoIn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8f9893a0-c03e-4f92-b77a-10088f5262ef", this.lang, "移入箱号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8f9893a0-c03e-4f92-b77a-10088f5262ef/placeHolder", this.lang, ""),
            "control": {"id":"8f9893a0-c03e-4f92-b77a-10088f5262ef","controltype":"text","require":false,"className":""}
        },
        {
            "id": "111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9",
            "labelCode": "MomDataTime",
            "code": "MomDataTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9", this.lang, "移库时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9/placeHolder", this.lang, ""),
            "control": {"id":"111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDataTime","endFieldCode":"MomDataTime"}
        },
        {
            "id": "f1c0c990-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"f1c0c990-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f1c0c990-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"f1c0c990-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "f1c0c990-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"f1c0c990-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f1c0c990-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f1c0c990-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"f1c0c990-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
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
            "id": "dd51e85d-caea-4959-967b-80dacea75bc7",
            "labelCode": "MomHandledBy.MomHandledBy_ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/dd51e85d-caea-4959-967b-80dacea75bc7", this.lang, "ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/dd51e85d-caea-4959-967b-80dacea75bc7/placeHolder", this.lang, ""),
            "control": {"id":"dd51e85d-caea-4959-967b-80dacea75bc7","controltype":"text","require":false,"className":""}
        },
        {
            "id": "02c5bb1b-2573-4b3a-8992-39df2bafef17",
            "labelCode": "MomHandledBy.MomHandledBy_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/02c5bb1b-2573-4b3a-8992-39df2bafef17", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/02c5bb1b-2573-4b3a-8992-39df2bafef17/placeHolder", this.lang, ""),
            "control": {"id":"02c5bb1b-2573-4b3a-8992-39df2bafef17","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9c589468-4299-4fc8-b2cd-1022434a083e",
            "labelCode": "MomHandledBy.MomHandledBy_Code",
            "code": "Code",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9c589468-4299-4fc8-b2cd-1022434a083e", this.lang, "编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9c589468-4299-4fc8-b2cd-1022434a083e/placeHolder", this.lang, ""),
            "control": {"id":"9c589468-4299-4fc8-b2cd-1022434a083e","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "76b780bf-79c4-4fac-a03e-bb0e72d52cc0",
            "labelCode": "MomTaskId",
            "code": "MomTaskId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/76b780bf-79c4-4fac-a03e-bb0e72d52cc0", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/76b780bf-79c4-4fac-a03e-bb0e72d52cc0/placeHolder", this.lang, ""),
            "control": {"id":"76b780bf-79c4-4fac-a03e-bb0e72d52cc0","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e0252b04-9203-417e-8243-a0c2505479e5",
            "labelCode": "MomWarehouseId.MomWarehouseId_MomWarehouseName",
            "code": "MomWarehouseName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0252b04-9203-417e-8243-a0c2505479e5", this.lang, "仓库名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0252b04-9203-417e-8243-a0c2505479e5/placeHolder", this.lang, ""),
            "control": {"id":"e0252b04-9203-417e-8243-a0c2505479e5","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9e6bd70e-fa12-40c4-a0e0-19659843dd5b",
            "labelCode": "MomProductionPlan.MomProductionPlan_momJobNumber",
            "code": "momJobNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9e6bd70e-fa12-40c4-a0e0-19659843dd5b", this.lang, "工号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9e6bd70e-fa12-40c4-a0e0-19659843dd5b/placeHolder", this.lang, ""),
            "control": {"id":"9e6bd70e-fa12-40c4-a0e0-19659843dd5b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "517829cb-2a03-4c1e-b9f9-46a366c6511a",
            "labelCode": "MomProductionPlan.MomProductionPlan_momPartsDrawingNumber",
            "code": "momPartsDrawingNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/517829cb-2a03-4c1e-b9f9-46a366c6511a", this.lang, "部件图号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/517829cb-2a03-4c1e-b9f9-46a366c6511a/placeHolder", this.lang, ""),
            "control": {"id":"517829cb-2a03-4c1e-b9f9-46a366c6511a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "88ccb60c-b51b-4ca0-a90b-9347b4d66c63",
            "labelCode": "MomPartList.MomPartList_Drawing",
            "code": "Drawing",
            "name": this.langService.transform("QueryScheme/query-scheme-1/88ccb60c-b51b-4ca0-a90b-9347b4d66c63", this.lang, "图号(零件图)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/88ccb60c-b51b-4ca0-a90b-9347b4d66c63/placeHolder", this.lang, ""),
            "control": {"id":"88ccb60c-b51b-4ca0-a90b-9347b4d66c63","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fe8b1727-102e-410a-b7c4-1fd6de72aafb",
            "labelCode": "MomPartList.MomPartList_CompCode",
            "code": "CompCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fe8b1727-102e-410a-b7c4-1fd6de72aafb", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fe8b1727-102e-410a-b7c4-1fd6de72aafb/placeHolder", this.lang, ""),
            "control": {"id":"fe8b1727-102e-410a-b7c4-1fd6de72aafb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9",
            "labelCode": "MomDataTime",
            "code": "MomDataTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9", this.lang, "移库时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9/placeHolder", this.lang, ""),
            "control": {"id":"111a9c4c-c060-4fbb-b7e5-9e4ecc7d08b9","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"MomDataTime","endFieldCode":"MomDataTime"}
        },
        {
            "id": "02c5bb1b-2573-4b3a-8992-39df2bafef17",
            "labelCode": "MomHandledBy.MomHandledBy_Name",
            "code": "Name",
            "name": this.langService.transform("QueryScheme/query-scheme-1/02c5bb1b-2573-4b3a-8992-39df2bafef17", this.lang, "名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/02c5bb1b-2573-4b3a-8992-39df2bafef17/placeHolder", this.lang, ""),
            "control": {"id":"02c5bb1b-2573-4b3a-8992-39df2bafef17","controltype":"text","require":false,"className":""}
        }]
                
                
}