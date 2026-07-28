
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
import { DgYjyheatTreatmentRepository } from '../../models/dgyjyheattreatmentrepository';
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
import { rootviewmodelRemoveRows1Handler } from '../../viewmodels/handlers/rootviewmodelremoverows1handler';
import { rootviewmodelselectOpenTk1Handler } from '../../viewmodels/handlers/rootviewmodelselectopentk1handler';
import { rootviewmodelstopdata1Handler } from '../../viewmodels/handlers/rootviewmodelstopdata1handler';
import { rootviewmodelopendata1Handler } from '../../viewmodels/handlers/rootviewmodelopendata1handler';
import { DgYjyheatTreatmentZFromFrmControllerService as DgYjyheatTreatmentZFromFrmControllerService1 } from '../../services/dgyjyheattreatmentzfrom_frm_controller';
import { DgYjyheatTreatmentProxy } from '../../models/dgyjyheattreatmentproxy';
import { Modalcontainer0549dgyjyheattreatmenttfromRootComponent } from '../../externalcomponents/modalcontainer_0549/dgyjyheattreatmenttfrom/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_0549' : Modalcontainer0549dgyjyheattreatmenttfromRootComponent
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
        { provide: Repository, useExisting: DgYjyheatTreatmentRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DgYjyheatTreatmentZFromFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '489d19bc-50b1-4ddd-aafc-ac9e616419ac' },
        DgYjyheatTreatmentProxy,
        DgYjyheatTreatmentRepository,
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
        { provide: FORM_ID, useValue: "b851985c-87f1-4b35-a666-137b30d1e844" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelselectOpenTk1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelstopdata1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopendata1Handler, multi: true },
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
        'button-delete': !this.viewModel.stateMachine['canRemove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': true,
        'button-edit': true,
        'button-delete': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelselectOpenTk1(args);
                break;
            case 'button-delete': 
                this.viewModel.rootviewmodelRemoveRows1(args);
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
            "id": "a2567ca0-c831-4bae-a5f0-fff68df7b1d7",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7/placeHolder", this.lang, ""),
            "control": {"id":"a2567ca0-c831-4bae-a5f0-fff68df7b1d7","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726/placeHolder", this.lang, ""),
            "control": {"id":"aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"Version","endFieldCode":"Version"}
        },
        {
            "id": "10e3eb94-db78-4aed-8d2d-2c7cfc995b57",
            "labelCode": "MomHeatNumber",
            "code": "MomHeatNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57", this.lang, "热处理典卡号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57/placeHolder", this.lang, ""),
            "control": {"id":"10e3eb94-db78-4aed-8d2d-2c7cfc995b57","controltype":"text","require":false,"className":""}
        },
        {
            "id": "30f6236c-eedf-4684-afa5-2e0b36ae5872",
            "labelCode": "MomPage",
            "code": "MomPage",
            "name": this.langService.transform("QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872", this.lang, "页数"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872/placeHolder", this.lang, ""),
            "control": {"id":"30f6236c-eedf-4684-afa5-2e0b36ae5872","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d04b14ec-17d5-4661-9005-6da2fd30fea2",
            "labelCode": "MomMaterial",
            "code": "MomMaterial",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2/placeHolder", this.lang, ""),
            "control": {"id":"d04b14ec-17d5-4661-9005-6da2fd30fea2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e1e18960-37e1-4e1a-9548-63092873002b",
            "labelCode": "MomHeatPreservation",
            "code": "MomHeatPreservation",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b", this.lang, "保温温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b/placeHolder", this.lang, ""),
            "control": {"id":"e1e18960-37e1-4e1a-9548-63092873002b","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "3d0bbc27-f733-459b-bd36-c7de68a9ab15",
            "labelCode": "MomUpperLimit",
            "code": "MomUpperLimit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15", this.lang, "上限温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15/placeHolder", this.lang, ""),
            "control": {"id":"3d0bbc27-f733-459b-bd36-c7de68a9ab15","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "4d41dbb3-6dfe-48d9-843f-1dcf9da9162d",
            "labelCode": "MomLowerLimit",
            "code": "MomLowerLimit",
            "name": this.langService.transform("QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d", this.lang, "下限温度"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d/placeHolder", this.lang, ""),
            "control": {"id":"4d41dbb3-6dfe-48d9-843f-1dcf9da9162d","controltype":"number","require":false,"className":"","textAlign":"left","precision":0,"isBigNumber":false}
        },
        {
            "id": "8f066ec1-b02e-4336-83c1-c161112a23b4",
            "labelCode": "MomAddTime",
            "code": "MomAddTime",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4", this.lang, "允许增加时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4/placeHolder", this.lang, ""),
            "control": {"id":"8f066ec1-b02e-4336-83c1-c161112a23b4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d2838fb7-5905-4db2-ab05-5e0065eaa552",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552/placeHolder", this.lang, ""),
            "control": {"id":"d2838fb7-5905-4db2-ab05-5e0065eaa552","controltype":"text","require":false,"className":""}
        },
        {
            "id": "0faf9783-04fd-4c6b-bf79-58b4b9526185",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185/placeHolder", this.lang, ""),
            "control": {"id":"0faf9783-04fd-4c6b-bf79-58b4b9526185","controltype":"text","require":false,"className":""}
        },
        {
            "id": "842e17c0-badb-4bd9-b7d1-c3664a152e9e",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e/placeHolder", this.lang, ""),
            "control": {"id":"842e17c0-badb-4bd9-b7d1-c3664a152e9e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "c6ab09a9-68b6-4d54-9f27-35567e917edf",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf/placeHolder", this.lang, ""),
            "control": {"id":"c6ab09a9-68b6-4d54-9f27-35567e917edf","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8adbb3b2-c8da-4319-933c-10d353bb8493",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493/placeHolder", this.lang, ""),
            "control": {"id":"8adbb3b2-c8da-4319-933c-10d353bb8493","controltype":"text","require":false,"className":""}
        },
        {
            "id": "6b4a97fd-da30-496a-a955-4a31ae865960",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960/placeHolder", this.lang, ""),
            "control": {"id":"6b4a97fd-da30-496a-a955-4a31ae865960","controltype":"text","require":false,"className":""}
        },
        {
            "id": "e6eac122-e16b-490b-9e08-14f04cb9cc01",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01/placeHolder", this.lang, ""),
            "control": {"id":"e6eac122-e16b-490b-9e08-14f04cb9cc01","controltype":"text","require":false,"className":""}
        },
        {
            "id": "83c31f02-3287-4842-b236-de869ef80681",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681/placeHolder", this.lang, ""),
            "control": {"id":"83c31f02-3287-4842-b236-de869ef80681","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d776b1d0-5d6d-436d-ac92-43edef4d9a26",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26/placeHolder", this.lang, ""),
            "control": {"id":"d776b1d0-5d6d-436d-ac92-43edef4d9a26","controltype":"text","require":false,"className":""}
        },
        {
            "id": "06f4559e-b421-45c9-9631-5a2eeb77f3ab",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab/placeHolder", this.lang, ""),
            "control": {"id":"06f4559e-b421-45c9-9631-5a2eeb77f3ab","controltype":"text","require":false,"className":""}
        },
        {
            "id": "24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "24bbcdb8-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"24bbcdb8-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"CreatedOn","endFieldCode":"CreatedOn"}
        },
        {
            "id": "24bbcdb8-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"24bbcdb8-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "24bbcdb8-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"24bbcdb8-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false,"startFieldCode":"LastChangedOn","endFieldCode":"LastChangedOn"}
        },
        {
            "id": "f203ece6-f12c-4383-82ad-97ca458418b7",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/true", this.lang, "true")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/false", this.lang, "false")
                    }]
            }
        },
        {
            "id": "68098d8f-b69e-456b-b560-46bdb5a89de4",
            "labelCode": "MomState",
            "code": "MomState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/true", this.lang, "停用")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/false", this.lang, "启用")
                    }]
            }
        },
        {
            "id": "28bc5c73-5ae7-4b8b-9078-6727bd2db7b3",
            "labelCode": "MomWorkshop.MomWorkshop",
            "code": "MomWorkshop",
            "name": this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjyheatTreatment.momWorkshop",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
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
            "id": "c2abfc0a-34ab-4ff2-a835-4452730fba82",
            "labelCode": "MomCoolingType",
            "code": "MomCoolingType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82", this.lang, "冷却方式"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82/placeHolder", this.lang, ""),
            "control": {"id":"c2abfc0a-34ab-4ff2-a835-4452730fba82","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "10e3eb94-db78-4aed-8d2d-2c7cfc995b57",
            "labelCode": "MomHeatNumber",
            "code": "MomHeatNumber",
            "name": this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57", this.lang, "热处理典卡号"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57/placeHolder", this.lang, ""),
            "control": {"id":"10e3eb94-db78-4aed-8d2d-2c7cfc995b57","controltype":"text","require":false,"className":""}
        },
        {
            "id": "d04b14ec-17d5-4661-9005-6da2fd30fea2",
            "labelCode": "MomMaterial",
            "code": "MomMaterial",
            "name": this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2", this.lang, "材质"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2/placeHolder", this.lang, ""),
            "control": {"id":"d04b14ec-17d5-4661-9005-6da2fd30fea2","controltype":"text","require":false,"className":""}
        },
        {
            "id": "68098d8f-b69e-456b-b560-46bdb5a89de4",
            "labelCode": "MomState",
            "code": "MomState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/placeHolder", this.lang, ""),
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
                        "name": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/true", this.lang, "停用")
                    },
                    {
                        "value": "false",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/false", this.lang, "启用")
                    }]
            }
        },
        {
            "id": "24bbcdb8-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"24bbcdb8-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "28bc5c73-5ae7-4b8b-9078-6727bd2db7b3",
            "labelCode": "MomWorkshop.MomWorkshop",
            "code": "MomWorkshop",
            "name": this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3", this.lang, "所属工厂"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "DgYjyheatTreatment.momWorkshop",
                "textField": "momFactoryName",
                "valueField": "id",
                "idField": "id",
                "helpId": "c7ab86fb-5953-4c35-8784-81648d7ed9a9",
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
            "id": "c2abfc0a-34ab-4ff2-a835-4452730fba82",
            "labelCode": "MomCoolingType",
            "code": "MomCoolingType",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82", this.lang, "冷却方式"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82/placeHolder", this.lang, ""),
            "control": {"id":"c2abfc0a-34ab-4ff2-a835-4452730fba82","controltype":"text","require":false,"modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        }]
                
                

    @NgSubscription({
        name: 'save',
        token: 'DgYjyheatTreatmentZFrom-DgYjyheatTreatmentTFrom-456442945',
    })
    public save(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}