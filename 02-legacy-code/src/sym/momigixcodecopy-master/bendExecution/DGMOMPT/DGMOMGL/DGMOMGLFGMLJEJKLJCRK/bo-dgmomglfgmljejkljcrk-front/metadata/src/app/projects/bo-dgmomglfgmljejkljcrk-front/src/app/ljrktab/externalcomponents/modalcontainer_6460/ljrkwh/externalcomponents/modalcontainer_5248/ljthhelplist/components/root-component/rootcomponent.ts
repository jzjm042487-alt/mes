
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
import { Modalcontainer5248ljthhelplistEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BACK_END_MESSAGE_HANDLER_TOKEN } from '@farris/devkit';
import { BackEndMessageHandler } from '@farris/command-services';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer5248ljthhelplistRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer5248ljthhelplistLJTHHelpVoRepository } from '../../models/ljthhelpvorepository';
import { Modalcontainer5248ljthhelplistLangService } from '../../lang/lang-pipe';

import { Modalcontainer5248ljthhelplistRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer5248ljthhelplistRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer5248ljthhelplistRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer5248ljthhelplistLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer5248ljthhelplistSearch1Handler } from '../../viewmodels/handlers/search1handler';
import { Modalcontainer5248ljthhelplistRemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Modalcontainer5248ljthhelplistAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer5248ljthhelplistView1Handler } from '../../viewmodels/handlers/view1handler';
import { Modalcontainer5248ljthhelplistEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer5248ljthhelplistRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Modalcontainer5248ljthhelplistFilter1Handler } from '../../viewmodels/handlers/filter1handler';
import { Modalcontainer5248ljthhelplistrootviewmodelinit1Handler } from '../../viewmodels/handlers/rootviewmodelinit1handler';
import { Modalcontainer5248ljthhelplistrootviewmodelinit21Handler } from '../../viewmodels/handlers/rootviewmodelinit21handler';
import { Modalcontainer5248ljthhelplistrootviewmodelFilter1Handler } from '../../viewmodels/handlers/rootviewmodelfilter1handler';
import { Modalcontainer5248ljthhelplisttoolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer5248ljthhelplistrootviewmodelClose1Handler } from '../../viewmodels/handlers/rootviewmodelclose1handler';
import { Modalcontainer5248ljthhelplistrootviewmodelinit22Handler } from '../../viewmodels/handlers/rootviewmodelinit22handler';
import { Modalcontainer5248ljthhelplisttoolBarItemClick2Handler } from '../../viewmodels/handlers/toolbaritemclick2handler';
import { Modalcontainer5248ljthhelplistrootviewmodelrukusearch1Handler } from '../../viewmodels/handlers/rootviewmodelrukusearch1handler';
import { Modalcontainer5248ljthhelplistrootviewmodeltuikusearch1Handler } from '../../viewmodels/handlers/rootviewmodeltuikusearch1handler';
import { Modalcontainer5248ljthhelplistpartDrawingNamePreEventCmdHandler } from '../../viewmodels/handlers/partdrawingnamepreeventcmdhandler';
import { LJTHHelpListFrmControllerService as LJTHHelpListFrmControllerService1 } from '../../services/ljthhelplist_frm_controller';
import { Modalcontainer5248ljthhelplistLJTHHelpVoProxy } from '../../models/ljthhelpvoproxy';

@Component({
    selector: 'app-ljthhelplistlaercomponentljthhelplistrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'LJTHHelpList-laer-component_ljthhelplist_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer5248ljthhelplistLJTHHelpVoRepository },
        Modalcontainer5248ljthhelplistLangService,
        { provide: NAMESPACE, useValue: 'LJTHHelpList-laer-component_ljthhelplist' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer5248ljthhelplistRootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer5248ljthhelplistRootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer5248ljthhelplistRootViewmodelUIState },
        LJTHHelpListFrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '44ecf90d-cb66-40ba-a5cc-475ea7551113' },
        Modalcontainer5248ljthhelplistLJTHHelpVoProxy,
        Modalcontainer5248ljthhelplistLJTHHelpVoRepository,
        { provide: ViewModel, useClass: Modalcontainer5248ljthhelplistRootViewmodel },
        { provide: Declaration, useClass: Modalcontainer5248ljthhelplistEventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer5248ljthhelplistLangService },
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

        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: CHANGE_SET_POLICY_TOKEN, useValue: 'valid' },
        { provide: BACK_END_MESSAGE_HANDLER_TOKEN, useClass: BackEndMessageHandler },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistSearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistrootviewmodelinit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistrootviewmodelinit21Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistrootviewmodelFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplisttoolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistrootviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistrootviewmodelinit22Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplisttoolBarItemClick2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistrootviewmodelrukusearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistrootviewmodeltuikusearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer5248ljthhelplistpartDrawingNamePreEventCmdHandler, multi: true },
        ]
})
export class Modalcontainer5248ljthhelplistRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer5248ljthhelplistRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer5248ljthhelplistLangService,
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
        this.viewModel.rootviewmodelinit1(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-view", this.lang, "查看"),
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-delete", this.lang, "删除"),
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_button-delete",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-plgq",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_toolBarItem-plgq", this.lang, "确定"),
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_toolBarItem-plgq",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "toolBarItem-zej2",
        "text": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_toolBarItem-zej2", this.lang, "按钮"),
        "resourceId": "modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_toolBarItem-zej2",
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
        'toolBarItem-plgq': false,
        'toolBarItem-zej2': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': false,
        'button-edit': false,
        'button-view': false,
        'button-delete': false,
        'toolBarItem-plgq': true,
        'toolBarItem-zej2': false,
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
            case 'toolBarItem-plgq': 
                this.viewModel.toolBarItemClick(args);
                this.trigger('addclick');
                break;
            case 'toolBarItem-zej2': 
                this.viewModel.toolBarItemClick2(args);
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
    SectionqueryschemesectionMainTitle = this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_Section/query-scheme-section/mainTitle", this.lang, "主标题");
    SectionqueryschemesectionSubTitle = this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_Section/query-scheme-section/subTitle", this.lang, "");
    filterTextqueryscheme1 = this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/filterText", this.lang, "");
    QuerySolutionqueryscheme1 = this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_query-scheme-1", this.lang, "默认筛选方案"); 
    fieldConfigsqueryscheme1 = [
        {
            "id": "0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8", this.lang, "ID"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8/placeHolder", this.lang, ""),
            "control": {"id":"0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
            "labelCode": "PartDrawingNumber",
            "code": "PartDrawingNumber",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00/placeHolder", this.lang, ""),
            "control": {"id":"4e9b5cb2-1867-4075-9098-af6fc46bdc00","controltype":"text","require":false,"className":""}
        },
        {
            "id": "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
            "labelCode": "ProcessRouteLine",
            "code": "ProcessRouteLine",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a", this.lang, "工艺路线"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a/placeHolder", this.lang, ""),
            "control": {"id":"96ff9ce9-ef35-4c09-bb99-4130d9b2663a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bb236412-e365-40d4-8b69-f3500ab7204e",
            "labelCode": "PartDrawingCode",
            "code": "PartDrawingCode",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e/placeHolder", this.lang, ""),
            "control": {"id":"bb236412-e365-40d4-8b69-f3500ab7204e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
            "labelCode": "PartDrawingName",
            "code": "PartDrawingName",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "LJTHHelpVo.partDrawingName",
                "textField": "plmName",
                "valueField": "plmName",
                "idField": "id",
                "helpId": "d1bb6e14-c30e-46e0-ba36-7e25b72dd018",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "panelWidth": 400,
                "singleSelect": false,
                "pageSize": 50,
                "pageList": "50,100,200,500",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                },
                "preEventCmd": ($event: any) => { return this.viewModel.partDrawingNamePreEventCmd($event);}
            }
        },
        {
            "id": "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
            "labelCode": "PartSpecifications",
            "code": "PartSpecifications",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5", this.lang, "零件规格"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5/placeHolder", this.lang, ""),
            "control": {"id":"3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "1da6dfac-4cd2-4fda-9757-51ccb403c6d5",
            "labelCode": "PartNumber",
            "code": "PartNumber",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5", this.lang, "零件数量"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5/placeHolder", this.lang, ""),
            "control": {"id":"1da6dfac-4cd2-4fda-9757-51ccb403c6d5","controltype":"number","require":false,"textAlign":"left","precision":2,"isBigNumber":false}
        },
        {
            "id": "86594f87-9be8-46c7-8db3-5a6a485feac3",
            "labelCode": "MomMaterial",
            "code": "MomMaterial",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3", this.lang, "材料"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3/placeHolder", this.lang, ""),
            "control": {"id":"86594f87-9be8-46c7-8db3-5a6a485feac3","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8eb00ac2-243e-4501-a6ce-9f492f8c0d34",
            "labelCode": "MomWeight",
            "code": "MomWeight",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34", this.lang, "重量"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34/placeHolder", this.lang, ""),
            "control": {"id":"8eb00ac2-243e-4501-a6ce-9f492f8c0d34","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "4e9b5cb2-1867-4075-9098-af6fc46bdc00",
            "labelCode": "PartDrawingNumber",
            "code": "PartDrawingNumber",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00", this.lang, "零件图号"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00/placeHolder", this.lang, ""),
            "control": {"id":"4e9b5cb2-1867-4075-9098-af6fc46bdc00","controltype":"text","require":false,"className":""}
        },
        {
            "id": "96ff9ce9-ef35-4c09-bb99-4130d9b2663a",
            "labelCode": "ProcessRouteLine",
            "code": "ProcessRouteLine",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a", this.lang, "工艺路线"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a/placeHolder", this.lang, ""),
            "control": {"id":"96ff9ce9-ef35-4c09-bb99-4130d9b2663a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "bb236412-e365-40d4-8b69-f3500ab7204e",
            "labelCode": "PartDrawingCode",
            "code": "PartDrawingCode",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e", this.lang, "零件编码"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e/placeHolder", this.lang, ""),
            "control": {"id":"bb236412-e365-40d4-8b69-f3500ab7204e","controltype":"text","require":false,"className":""}
        },
        {
            "id": "3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5",
            "labelCode": "PartSpecifications",
            "code": "PartSpecifications",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5", this.lang, "零件规格"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5/placeHolder", this.lang, ""),
            "control": {"id":"3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5","controltype":"text","require":false,"className":"","modalConfig":{"modalCmp":null,"mapFields":null,"showHeader":true,"title":"","showCloseButton":true,"showMaxButton":true,"width":800,"height":600,"showFooterButtons":true,"footerButtons":[]}}
        },
        {
            "id": "bc36ada7-e5d0-4a8a-8b86-f97c63331eb1",
            "labelCode": "PartDrawingName",
            "code": "PartDrawingName",
            "name": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1", this.lang, "零件名称"),
            "placeHolder": this.langService.transform("modalcontainer_6460_ljrkwh_modalcontainer_5248_ljthhelplist_QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1/placeHolder", this.lang, ""),
            "control": {
                "controltype": "combolist-help",
                "require": false,
                "uri": "LJTHHelpVo.partDrawingName",
                "textField": "plmName",
                "valueField": "plmName",
                "idField": "id",
                "helpId": "d1bb6e14-c30e-46e0-ba36-7e25b72dd018",
                "displayType": "List",
                "loadTreeDataType": 'default',
                "enableFullTree": false,
                "editable": false,
                "panelWidth": 400,
                "singleSelect": false,
                "pageSize": 50,
                "pageList": "50,100,200,500",
                "expandLevel": -1,
                "context": {
                    "enableExtendLoadMethod": true
                },
                "preEventCmd": ($event: any) => { return this.viewModel.partDrawingNamePreEventCmd($event);}
            }
        }]
                
                
}