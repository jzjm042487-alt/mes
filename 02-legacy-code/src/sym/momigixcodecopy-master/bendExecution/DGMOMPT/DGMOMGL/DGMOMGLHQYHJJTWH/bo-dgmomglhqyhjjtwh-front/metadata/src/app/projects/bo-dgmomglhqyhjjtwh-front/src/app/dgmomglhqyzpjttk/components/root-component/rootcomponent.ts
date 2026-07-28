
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
import { DGMOMHQYZPJTRepository } from '../../models/dgmomhqyzpjtrepository';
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
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelmymethod1Handler } from '../../viewmodels/handlers/rootviewmodelmymethod1handler';
import { rootviewmodelmymethod2Handler } from '../../viewmodels/handlers/rootviewmodelmymethod2handler';
import { DGMOMGLHQYZPJTTKFrmControllerService as DGMOMGLHQYZPJTTKFrmControllerService1 } from '../../services/dgmomglhqyzpjttk_frm_controller';
import { DGMOMHQYZPJTProxy } from '../../models/dgmomhqyzpjtproxy';
import { Modalcontainer0638dgmomglhqyzpjtwhRootComponent } from '../../externalcomponents/modalcontainer_0638/dgmomglhqyzpjtwh/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_0638' : Modalcontainer0638dgmomglhqyzpjtwhRootComponent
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
        { provide: Repository, useExisting: DGMOMHQYZPJTRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMGLHQYZPJTTKFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DGMOMHQYZPJTProxy,
        DGMOMHQYZPJTRepository,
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
        { provide: FORM_ID, useValue: "b13807a1-1a52-4acd-a195-5b50954c5f45" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelmymethod2Handler, multi: true },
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
            'button-view': true,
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
                this.viewModel.rootviewmodelRemoveRows1(args);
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
            "id": "73e5d149-2c20-43e3-b6ff-1073bd93b0e1",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/73e5d149-2c20-43e3-b6ff-1073bd93b0e1", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/73e5d149-2c20-43e3-b6ff-1073bd93b0e1/placeHolder", this.lang, ""),
            "control": {"id":"73e5d149-2c20-43e3-b6ff-1073bd93b0e1","controltype":"text","require":false,"className":""}
        },
        {
            "id": "698a6d0e-5c34-4f3e-b10c-c658140686a6",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/698a6d0e-5c34-4f3e-b10c-c658140686a6", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/698a6d0e-5c34-4f3e-b10c-c658140686a6/placeHolder", this.lang, ""),
            "control": {"id":"698a6d0e-5c34-4f3e-b10c-c658140686a6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
            "labelCode": "DiagramName",
            "code": "DiagramName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f4dc733f-7dda-426d-8b14-0a1099c70a5a", this.lang, "简图名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f4dc733f-7dda-426d-8b14-0a1099c70a5a/placeHolder", this.lang, ""),
            "control": {"id":"f4dc733f-7dda-426d-8b14-0a1099c70a5a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
            "labelCode": "DiagramCode",
            "code": "DiagramCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1a1fe30e-7413-4d22-a1d7-8e4b78370155", this.lang, "简图编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1a1fe30e-7413-4d22-a1d7-8e4b78370155/placeHolder", this.lang, ""),
            "control": {"id":"1a1fe30e-7413-4d22-a1d7-8e4b78370155","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35ced85a-4fd6-49ff-a18a-f466a068f905",
            "labelCode": "DiagramFileUP.AttachmentId",
            "code": "AttachmentId",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-4fd6-49ff-a18a-f466a068f905", this.lang, "附件Id"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-4fd6-49ff-a18a-f466a068f905/placeHolder", this.lang, ""),
            "control": {"id":"35ced85a-4fd6-49ff-a18a-f466a068f905","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35ced85a-1497-4526-86f9-290aab400e0b",
            "labelCode": "DiagramFileUP.FileName",
            "code": "FileName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-1497-4526-86f9-290aab400e0b", this.lang, "附件名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-1497-4526-86f9-290aab400e0b/placeHolder", this.lang, ""),
            "control": {"id":"35ced85a-1497-4526-86f9-290aab400e0b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "35ced85a-dd56-4cab-a54b-577a65f9eb6e",
            "labelCode": "DiagramFileUP.FileSize",
            "code": "FileSize",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-dd56-4cab-a54b-577a65f9eb6e", this.lang, "附件大小"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-dd56-4cab-a54b-577a65f9eb6e/placeHolder", this.lang, ""),
            "control": {"id":"35ced85a-dd56-4cab-a54b-577a65f9eb6e","controltype":"number","require":false,"className":"","textAlign":"left","precision":8,"isBigNumber":false}
        },
        {
            "id": "35ced85a-a1f5-4f6c-9c82-ddb10864c652",
            "labelCode": "DiagramFileUP.FileCreateTime",
            "code": "FileCreateTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-a1f5-4f6c-9c82-ddb10864c652", this.lang, "附件上传时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/35ced85a-a1f5-4f6c-9c82-ddb10864c652/placeHolder", this.lang, ""),
            "control": {"id":"35ced85a-a1f5-4f6c-9c82-ddb10864c652","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"FileCreateTime","endFieldCode":"FileCreateTime"}
        },
        {
            "id": "0860ee7b-b8a4-4168-a569-10ad23900906",
            "labelCode": "DiagramFileimg",
            "code": "DiagramFileimg",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0860ee7b-b8a4-4168-a569-10ad23900906", this.lang, "简图图片"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0860ee7b-b8a4-4168-a569-10ad23900906/placeHolder", this.lang, ""),
            "control": {"id":"0860ee7b-b8a4-4168-a569-10ad23900906","controltype":"text","require":false,"className":""}
        },
        {
            "id": "fdac0b52-be87-4e4b-beb8-65af1d002b7b",
            "labelCode": "MomCreateEdit",
            "code": "MomCreateEdit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/fdac0b52-be87-4e4b-beb8-65af1d002b7b", this.lang, "数据新增和更新的人和时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/fdac0b52-be87-4e4b-beb8-65af1d002b7b/placeHolder", this.lang, ""),
            "control": {"id":"fdac0b52-be87-4e4b-beb8-65af1d002b7b","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c1e2df26-8662-49e5-817d-65016653f54c",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "eccfb600-c61c-4490-9813-a095d72ec2a2",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "2",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "true",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2/control/enumValues/false", this.lang, "false")
                    }]
            }
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "f4dc733f-7dda-426d-8b14-0a1099c70a5a",
            "labelCode": "DiagramName",
            "code": "DiagramName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f4dc733f-7dda-426d-8b14-0a1099c70a5a", this.lang, "简图名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f4dc733f-7dda-426d-8b14-0a1099c70a5a/placeHolder", this.lang, ""),
            "control": {"id":"f4dc733f-7dda-426d-8b14-0a1099c70a5a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1a1fe30e-7413-4d22-a1d7-8e4b78370155",
            "labelCode": "DiagramCode",
            "code": "DiagramCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1a1fe30e-7413-4d22-a1d7-8e4b78370155", this.lang, "简图编号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1a1fe30e-7413-4d22-a1d7-8e4b78370155/placeHolder", this.lang, ""),
            "control": {"id":"1a1fe30e-7413-4d22-a1d7-8e4b78370155","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'saveclick',
        token: 'DGMOMGLHQYZPJTTK-DGMOMGLHQYZPJTWH-29873994',
    })
    public saveclick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}