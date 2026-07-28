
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
import { DGMOMGLSYMSTJLBRepository } from '../../models/dgmomglsymstjlbrepository';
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
import { rootRemoveRows1Handler } from '../../viewmodels/handlers/rootremoverows1handler';
import { rootOpenDialog1Handler } from '../../viewmodels/handlers/rootopendialog1handler';
import { rootOpenDialog2Handler } from '../../viewmodels/handlers/rootopendialog2handler';
import { rootOpenDialog3Handler } from '../../viewmodels/handlers/rootopendialog3handler';
import { DGMOMGLSYMSTJLBProxy } from '../../models/dgmomglsymstjlbproxy';
import { Modalcontainer0740tkstjlmxwhRootComponent } from '../../externalcomponents/modalcontainer_0740/tkstjlmxwh/components/root-component/rootcomponent';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


const FORM_CONTROLS = {
    'modalcontainer_0740' : Modalcontainer0740tkstjlmxwhRootComponent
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
        { provide: Repository, useExisting: DGMOMGLSYMSTJLBRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '62d333d3-1998-4e04-a662-a3a25e902e4b' },
        DGMOMGLSYMSTJLBProxy,
        DGMOMGLSYMSTJLBRepository,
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
        { provide: FORM_ID, useValue: "e9817dc3-f55d-40e2-80ea-8f934044c1ba" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootOpenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootOpenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootOpenDialog3Handler, multi: true },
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
                this.viewModel.rootOpenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootOpenDialog2(args);
                break;
            case 'button-view': 
                this.viewModel.rootOpenDialog3(args);
                break;
            case 'button-delete': 
                this.viewModel.rootRemoveRows1(args);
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
            "id": "52b7f825-1636-4c75-b9e0-5848cb962271",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/52b7f825-1636-4c75-b9e0-5848cb962271", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/52b7f825-1636-4c75-b9e0-5848cb962271/placeHolder", this.lang, ""),
            "control": {"id":"52b7f825-1636-4c75-b9e0-5848cb962271","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "4c0235e3-6601-46d7-a4fd-8c63d5e59272",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4c0235e3-6601-46d7-a4fd-8c63d5e59272", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4c0235e3-6601-46d7-a4fd-8c63d5e59272/placeHolder", this.lang, ""),
            "control": {"id":"4c0235e3-6601-46d7-a4fd-8c63d5e59272","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "e0b0d77a-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"e0b0d77a-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e0b0d77a-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"e0b0d77a-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "e0b0d77a-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"e0b0d77a-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e0b0d77a-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"e0b0d77a-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "e0b0d77a-a671-4a90-82ba-273972ffa1ab",
            "labelCode": "MomCreateEdit.CreatedById",
            "code": "CreatedById",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-a671-4a90-82ba-273972ffa1ab", this.lang, "创建人ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-a671-4a90-82ba-273972ffa1ab/placeHolder", this.lang, ""),
            "control": {"id":"e0b0d77a-a671-4a90-82ba-273972ffa1ab","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e0b0d77a-bc80-478d-a669-a4728588686c",
            "labelCode": "MomCreateEdit.LastChangedById",
            "code": "LastChangedById",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-bc80-478d-a669-a4728588686c", this.lang, "最后修改人ID"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e0b0d77a-bc80-478d-a669-a4728588686c/placeHolder", this.lang, ""),
            "control": {"id":"e0b0d77a-bc80-478d-a669-a4728588686c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c2a0b333-847c-4233-8fc3-1b8e53fe1a0b",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c2a0b333-847c-4233-8fc3-1b8e53fe1a0b/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "555edfe7-6172-4534-867e-2469b93c55f8",
            "labelCode": "taskNumber",
            "code": "taskNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/555edfe7-6172-4534-867e-2469b93c55f8", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/555edfe7-6172-4534-867e-2469b93c55f8/placeHolder", this.lang, ""),
            "control": {"id":"555edfe7-6172-4534-867e-2469b93c55f8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d5fde77f-7efc-4441-a630-6e1d299b9de1",
            "labelCode": "taskStatus",
            "code": "taskStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1", this.lang, "任务状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/control/enumValues/0", this.lang, "进行中")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/control/enumValues/1", this.lang, "已完成")
                    }]
            }
        },
        {
            "id": "406b63d2-d9c1-40a1-b0d7-78c9825e5a53",
            "labelCode": "userId",
            "code": "userId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/406b63d2-d9c1-40a1-b0d7-78c9825e5a53", this.lang, "刷题人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/406b63d2-d9c1-40a1-b0d7-78c9825e5a53/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLSYMSTJLB.userId",
                "textField": "name",
                "valueField": "id",
                "idField": "id",
                "helpId": "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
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
            "id": "ecb49a81-e6bc-47b3-92c8-d45e8dd10c70",
            "labelCode": "stUser",
            "code": "stUser",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ecb49a81-e6bc-47b3-92c8-d45e8dd10c70", this.lang, "刷题人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ecb49a81-e6bc-47b3-92c8-d45e8dd10c70/placeHolder", this.lang, ""),
            "control": {"id":"ecb49a81-e6bc-47b3-92c8-d45e8dd10c70","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0b8751d1-6add-4e64-ad68-e760878bf4b5",
            "labelCode": "startTime",
            "code": "startTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0b8751d1-6add-4e64-ad68-e760878bf4b5", this.lang, "开始时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0b8751d1-6add-4e64-ad68-e760878bf4b5/placeHolder", this.lang, ""),
            "control": {"id":"0b8751d1-6add-4e64-ad68-e760878bf4b5","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"startTime","endFieldCode":"startTime"}
        },
        {
            "id": "8bfa4710-e9f1-409b-b30d-8d3e76f363a7",
            "labelCode": "endTime",
            "code": "endTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8bfa4710-e9f1-409b-b30d-8d3e76f363a7", this.lang, "结束时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8bfa4710-e9f1-409b-b30d-8d3e76f363a7/placeHolder", this.lang, ""),
            "control": {"id":"8bfa4710-e9f1-409b-b30d-8d3e76f363a7","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"endTime","endFieldCode":"endTime"}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "555edfe7-6172-4534-867e-2469b93c55f8",
            "labelCode": "taskNumber",
            "code": "taskNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/555edfe7-6172-4534-867e-2469b93c55f8", this.lang, "任务编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/555edfe7-6172-4534-867e-2469b93c55f8/placeHolder", this.lang, ""),
            "control": {"id":"555edfe7-6172-4534-867e-2469b93c55f8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d5fde77f-7efc-4441-a630-6e1d299b9de1",
            "labelCode": "taskStatus",
            "code": "taskStatus",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1", this.lang, "任务状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/control/enumValues/0", this.lang, "进行中")
                    },
                    {
                        "value": "1",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/d5fde77f-7efc-4441-a630-6e1d299b9de1/control/enumValues/1", this.lang, "已完成")
                    }]
            }
        },
        {
            "id": "406b63d2-d9c1-40a1-b0d7-78c9825e5a53",
            "labelCode": "userId",
            "code": "userId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/406b63d2-d9c1-40a1-b0d7-78c9825e5a53", this.lang, "刷题人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/406b63d2-d9c1-40a1-b0d7-78c9825e5a53/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DGMOMGLSYMSTJLB.userId",
                "textField": "name",
                "valueField": "id",
                "idField": "id",
                "helpId": "915a0b20-975a-4df1-8cfd-888c3dda0009",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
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
        name: 'saveClick',
        token: 'TKSTJLList-TKSTJLMXWH-922492889',
    })
    public saveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}