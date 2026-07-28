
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
import { DGMOMHQYBCGLRepository } from '../../models/dgmomhqybcglrepository';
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
import { submitWithBizDefKey1Handler } from '../../viewmodels/handlers/submitwithbizdefkey1handler';
import { cancelSubmitWithDataId1Handler } from '../../viewmodels/handlers/cancelsubmitwithdataid1handler';
import { rootviewmodelopenDialog1Handler } from '../../viewmodels/handlers/rootviewmodelopendialog1handler';
import { rootviewmodelopenDialog2Handler } from '../../viewmodels/handlers/rootviewmodelopendialog2handler';
import { rootviewmodelopenDialog3Handler } from '../../viewmodels/handlers/rootviewmodelopendialog3handler';
import { rootviewmodelisDelete1Handler } from '../../viewmodels/handlers/rootviewmodelisdelete1handler';
import { DGMOMHQYBCGLFormFrmControllerService as DGMOMHQYBCGLFormFrmControllerService1 } from '../../services/dgmomhqybcglform_frm_controller';
import { DGMOMHQYBCGLProxy } from '../../models/dgmomhqybcglproxy';
import { Modalcontainer1009dgmomhqybcglwhformRootComponent } from '../../externalcomponents/modalcontainer_1009/dgmomhqybcglwhform/components/root-component/rootcomponent';

const FORM_CONTROLS = {
    'modalcontainer_1009' : Modalcontainer1009dgmomhqybcglwhformRootComponent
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
        { provide: Repository, useExisting: DGMOMHQYBCGLRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: RootViewmodelForm },
        { provide: StateMachine, useClass: RootViewmodelStateMachine },
        { provide: UIState, useClass: RootViewmodelUIState },
        DGMOMHQYBCGLFormFrmControllerService1,
        FrameworkSessionService,
        UriService,
        DGMOMHQYBCGLProxy,
        DGMOMHQYBCGLRepository,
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
        { provide: FORM_ID, useValue: "c47df27b-6495-4468-bd5d-4a34b417e72b" },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: submitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: cancelSubmitWithDataId1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelopenDialog3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: rootviewmodelisDelete1Handler, multi: true },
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
                'button-delete': !this.viewModel.stateMachine['canRemove'],
            }
        this.pageHeaderToolbarToolbarItemsStates.next(pageHeaderToolbarToolbarItemsstates);
        });
        
        this.stateMachine.stateChange.subscribe(() => {
            
            const pageHeaderToolbarToolbarItemsvisibleStates = {
            'button-add': true,
            'button-edit': true,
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
        "text": this.langService.transform("button-edit", this.lang, "修改"),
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

    pageHeaderToolbarToolbarItemsStates = new BehaviorSubject({});
    pageHeaderToolbarToolbarItemsVisibleStates = new BehaviorSubject({});

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.rootviewmodelopenDialog1(args);
                break;
            case 'button-edit': 
                this.viewModel.rootviewmodelopenDialog2(args);
                break;
            case 'button-delete': 
                this.viewModel.RemoveRows1(args);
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
            "id": "0ed430d1-4f6e-4c91-9998-39a11405da45",
            "labelCode": "ID",
            "code": "ID",
            "name": this.langService.transform("QueryScheme/query-scheme-1/0ed430d1-4f6e-4c91-9998-39a11405da45", this.lang, "主键"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/0ed430d1-4f6e-4c91-9998-39a11405da45/placeHolder", this.lang, ""),
            "control": {"id":"0ed430d1-4f6e-4c91-9998-39a11405da45","controltype":"text","require":false,"className":""}
        },
        {
            "id": "69f290fc-14e7-404b-be39-4cc9acd84482",
            "labelCode": "Version",
            "code": "Version",
            "name": this.langService.transform("QueryScheme/query-scheme-1/69f290fc-14e7-404b-be39-4cc9acd84482", this.lang, "版本"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/69f290fc-14e7-404b-be39-4cc9acd84482/placeHolder", this.lang, ""),
            "control": {"id":"69f290fc-14e7-404b-be39-4cc9acd84482","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "f52b4cef-0101-468f-ae3f-40c76c0f06b0",
            "labelCode": "BillStatus.BillState",
            "code": "BillState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0", this.lang, "状态"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/placeHolder", this.lang, ""),
            "control": {
                "controltype": "dropdown",
                "require": false,
                "valueType": "1",
                "multiSelect": false,
                "enumValues": [
                    {
                        "value": "Billing",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing", this.lang, "制单")
                    },
                    {
                        "value": "SubmitApproval",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval", this.lang, "提交审批")
                    },
                    {
                        "value": "Approved",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved", this.lang, "审批通过")
                    },
                    {
                        "value": "ApprovalNotPassed",
                        "name": this.langService.transform("QueryScheme/query-scheme-1/f52b4cef-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed", this.lang, "审批不通过")
                    }]
            }
        },
        {
            "id": "1e793920-ad8f-4da3-a430-c8a7f2162135",
            "labelCode": "ProcessInstance.ProcessInstance",
            "code": "ProcessInstance",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1e793920-ad8f-4da3-a430-c8a7f2162135", this.lang, "流程实例"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1e793920-ad8f-4da3-a430-c8a7f2162135/placeHolder", this.lang, ""),
            "control": {"id":"1e793920-ad8f-4da3-a430-c8a7f2162135","controltype":"text","require":false,"className":""}
        },
        {
            "id": "7d5d9126-c4f1-47a6-b49d-a5006470af19",
            "labelCode": "MomClassesCode",
            "code": "MomClassesCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7d5d9126-c4f1-47a6-b49d-a5006470af19", this.lang, "班次编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7d5d9126-c4f1-47a6-b49d-a5006470af19/placeHolder", this.lang, ""),
            "control": {"id":"7d5d9126-c4f1-47a6-b49d-a5006470af19","controltype":"text","require":false,"className":""}
        },
        {
            "id": "01b87da2-4022-4e99-bdbb-a2581eb024bb",
            "labelCode": "MomClassesName",
            "code": "MomClassesName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/01b87da2-4022-4e99-bdbb-a2581eb024bb", this.lang, "班次名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/01b87da2-4022-4e99-bdbb-a2581eb024bb/placeHolder", this.lang, ""),
            "control": {"id":"01b87da2-4022-4e99-bdbb-a2581eb024bb","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9aad5f95-7ee7-4806-8705-07bc8a92d2b3",
            "labelCode": "MomAttendanceStart",
            "code": "MomAttendanceStart",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9aad5f95-7ee7-4806-8705-07bc8a92d2b3", this.lang, "考勤开始时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9aad5f95-7ee7-4806-8705-07bc8a92d2b3/placeHolder", this.lang, ""),
            "control": {"id":"9aad5f95-7ee7-4806-8705-07bc8a92d2b3","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "b6f72f0c-85c4-4635-9a63-b3dab735f8c0",
            "labelCode": "MomAttendanceEnd",
            "code": "MomAttendanceEnd",
            "name": this.langService.transform("QueryScheme/query-scheme-1/b6f72f0c-85c4-4635-9a63-b3dab735f8c0", this.lang, "考勤接收时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/b6f72f0c-85c4-4635-9a63-b3dab735f8c0/placeHolder", this.lang, ""),
            "control": {"id":"b6f72f0c-85c4-4635-9a63-b3dab735f8c0","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "c8cf3f97-6e87-4369-a793-66e3820df384",
            "labelCode": "MomAffiliatedCompany",
            "code": "MomAffiliatedCompany",
            "name": this.langService.transform("QueryScheme/query-scheme-1/c8cf3f97-6e87-4369-a793-66e3820df384", this.lang, "所属公司"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/c8cf3f97-6e87-4369-a793-66e3820df384/placeHolder", this.lang, ""),
            "control": {"id":"c8cf3f97-6e87-4369-a793-66e3820df384","controltype":"text","require":false,"className":""}
        },
        {
            "id": "cf869b4f-bd38-45f8-8f64-c0d2c20760c6",
            "labelCode": "MomBy1",
            "code": "MomBy1",
            "name": this.langService.transform("QueryScheme/query-scheme-1/cf869b4f-bd38-45f8-8f64-c0d2c20760c6", this.lang, "备用字段1"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/cf869b4f-bd38-45f8-8f64-c0d2c20760c6/placeHolder", this.lang, ""),
            "control": {"id":"cf869b4f-bd38-45f8-8f64-c0d2c20760c6","controltype":"text","require":false,"className":""}
        },
        {
            "id": "8bbbba7c-084a-4840-88c4-eaf019876794",
            "labelCode": "MomBy2",
            "code": "MomBy2",
            "name": this.langService.transform("QueryScheme/query-scheme-1/8bbbba7c-084a-4840-88c4-eaf019876794", this.lang, "备用字段2"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/8bbbba7c-084a-4840-88c4-eaf019876794/placeHolder", this.lang, ""),
            "control": {"id":"8bbbba7c-084a-4840-88c4-eaf019876794","controltype":"text","require":false,"className":""}
        },
        {
            "id": "9abe0e74-687b-4ca1-8948-863ed2987e01",
            "labelCode": "MomBy3",
            "code": "MomBy3",
            "name": this.langService.transform("QueryScheme/query-scheme-1/9abe0e74-687b-4ca1-8948-863ed2987e01", this.lang, "备用字段3"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/9abe0e74-687b-4ca1-8948-863ed2987e01/placeHolder", this.lang, ""),
            "control": {"id":"9abe0e74-687b-4ca1-8948-863ed2987e01","controltype":"text","require":false,"className":""}
        },
        {
            "id": "044106e8-3ab2-4b67-83eb-5f2415fcc397",
            "labelCode": "MomBy4",
            "code": "MomBy4",
            "name": this.langService.transform("QueryScheme/query-scheme-1/044106e8-3ab2-4b67-83eb-5f2415fcc397", this.lang, "备用字段4"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/044106e8-3ab2-4b67-83eb-5f2415fcc397/placeHolder", this.lang, ""),
            "control": {"id":"044106e8-3ab2-4b67-83eb-5f2415fcc397","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1b993f02-cf41-4f59-ab41-1774b4a415d4",
            "labelCode": "MomBy5",
            "code": "MomBy5",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1b993f02-cf41-4f59-ab41-1774b4a415d4", this.lang, "备用字段5"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1b993f02-cf41-4f59-ab41-1774b4a415d4/placeHolder", this.lang, ""),
            "control": {"id":"1b993f02-cf41-4f59-ab41-1774b4a415d4","controltype":"text","require":false,"className":""}
        },
        {
            "id": "739b2b2e-6dd0-49e2-985b-057a1be39e1c",
            "labelCode": "MomBy6",
            "code": "MomBy6",
            "name": this.langService.transform("QueryScheme/query-scheme-1/739b2b2e-6dd0-49e2-985b-057a1be39e1c", this.lang, "备用字段6"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/739b2b2e-6dd0-49e2-985b-057a1be39e1c/placeHolder", this.lang, ""),
            "control": {"id":"739b2b2e-6dd0-49e2-985b-057a1be39e1c","controltype":"text","require":false,"className":""}
        },
        {
            "id": "ef0bf367-6531-439b-bfa6-03f4c7c73dda",
            "labelCode": "MomBy7",
            "code": "MomBy7",
            "name": this.langService.transform("QueryScheme/query-scheme-1/ef0bf367-6531-439b-bfa6-03f4c7c73dda", this.lang, "备用字段7"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/ef0bf367-6531-439b-bfa6-03f4c7c73dda/placeHolder", this.lang, ""),
            "control": {"id":"ef0bf367-6531-439b-bfa6-03f4c7c73dda","controltype":"text","require":false,"className":""}
        },
        {
            "id": "f0fdf091-8942-41e9-abe8-a4d2cbe7af78",
            "labelCode": "MomBy8",
            "code": "MomBy8",
            "name": this.langService.transform("QueryScheme/query-scheme-1/f0fdf091-8942-41e9-abe8-a4d2cbe7af78", this.lang, "备用字段8"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/f0fdf091-8942-41e9-abe8-a4d2cbe7af78/placeHolder", this.lang, ""),
            "control": {"id":"f0fdf091-8942-41e9-abe8-a4d2cbe7af78","controltype":"text","require":false,"className":""}
        },
        {
            "id": "5c73bb9b-c4f8-4875-968e-1e863fe8890a",
            "labelCode": "MomBy9",
            "code": "MomBy9",
            "name": this.langService.transform("QueryScheme/query-scheme-1/5c73bb9b-c4f8-4875-968e-1e863fe8890a", this.lang, "备用字段9"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/5c73bb9b-c4f8-4875-968e-1e863fe8890a/placeHolder", this.lang, ""),
            "control": {"id":"5c73bb9b-c4f8-4875-968e-1e863fe8890a","controltype":"text","require":false,"className":""}
        },
        {
            "id": "1e36f322-e809-4fc6-877c-fdf60a68a929",
            "labelCode": "MomBy10",
            "code": "MomBy10",
            "name": this.langService.transform("QueryScheme/query-scheme-1/1e36f322-e809-4fc6-877c-fdf60a68a929", this.lang, "备用字段10"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/1e36f322-e809-4fc6-877c-fdf60a68a929/placeHolder", this.lang, ""),
            "control": {"id":"1e36f322-e809-4fc6-877c-fdf60a68a929","controltype":"text","require":false,"className":""}
        },
        {
            "id": "20f4eca0-cbd0-415b-b9b5-2dd85c02e3d8",
            "labelCode": "MomCreateEdit.CreatedBy",
            "code": "CreatedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-cbd0-415b-b9b5-2dd85c02e3d8", this.lang, "创建人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder", this.lang, ""),
            "control": {"id":"20f4eca0-cbd0-415b-b9b5-2dd85c02e3d8","controltype":"text","require":false,"className":""}
        },
        {
            "id": "20f4eca0-1961-459e-8e08-c613ea144d1c",
            "labelCode": "MomCreateEdit.CreatedOn",
            "code": "CreatedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-1961-459e-8e08-c613ea144d1c", this.lang, "创建时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-1961-459e-8e08-c613ea144d1c/placeHolder", this.lang, ""),
            "control": {"id":"20f4eca0-1961-459e-8e08-c613ea144d1c","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "20f4eca0-db7d-4441-a911-2d11ca7e8a44",
            "labelCode": "MomCreateEdit.LastChangedBy",
            "code": "LastChangedBy",
            "name": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-db7d-4441-a911-2d11ca7e8a44", this.lang, "最后修改人"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-db7d-4441-a911-2d11ca7e8a44/placeHolder", this.lang, ""),
            "control": {"id":"20f4eca0-db7d-4441-a911-2d11ca7e8a44","controltype":"text","require":false,"className":""}
        },
        {
            "id": "20f4eca0-495b-4f29-a8fa-30644dd72fe6",
            "labelCode": "MomCreateEdit.LastChangedOn",
            "code": "LastChangedOn",
            "name": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-495b-4f29-a8fa-30644dd72fe6", this.lang, "最后修改时间"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/20f4eca0-495b-4f29-a8fa-30644dd72fe6/placeHolder", this.lang, ""),
            "control": {"id":"20f4eca0-495b-4f29-a8fa-30644dd72fe6","controltype":"date","require":false,"format":"yyyy-MM-dd","weekSelect":false}
        },
        {
            "id": "6e7cbbcd-c968-491c-be86-e8a803657155",
            "labelCode": "MomlsAbandon",
            "code": "MomlsAbandon",
            "name": this.langService.transform("QueryScheme/query-scheme-1/6e7cbbcd-c968-491c-be86-e8a803657155", this.lang, "是否弃用(0:否，1: 是)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/6e7cbbcd-c968-491c-be86-e8a803657155/placeHolder", this.lang, ""),
            "control": {"id":"6e7cbbcd-c968-491c-be86-e8a803657155","controltype":"text","require":false,"className":""}
        },
        {
            "id": "13437549-5df2-41b0-8fb8-61f77918f034",
            "labelCode": "MomDataState",
            "code": "MomDataState",
            "name": this.langService.transform("QueryScheme/query-scheme-1/13437549-5df2-41b0-8fb8-61f77918f034", this.lang, "数据状态(0:有效，1:无效)"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/13437549-5df2-41b0-8fb8-61f77918f034/placeHolder", this.lang, ""),
            "control": {"id":"13437549-5df2-41b0-8fb8-61f77918f034","controltype":"text","require":false,"className":""}
        }]
    presetFieldConfigsqueryscheme1 = [
        {
            "id": "7d5d9126-c4f1-47a6-b49d-a5006470af19",
            "labelCode": "MomClassesCode",
            "code": "MomClassesCode",
            "name": this.langService.transform("QueryScheme/query-scheme-1/7d5d9126-c4f1-47a6-b49d-a5006470af19", this.lang, "班次编码"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/7d5d9126-c4f1-47a6-b49d-a5006470af19/placeHolder", this.lang, ""),
            "control": {"id":"7d5d9126-c4f1-47a6-b49d-a5006470af19","controltype":"text","require":false,"className":""}
        },
        {
            "id": "01b87da2-4022-4e99-bdbb-a2581eb024bb",
            "labelCode": "MomClassesName",
            "code": "MomClassesName",
            "name": this.langService.transform("QueryScheme/query-scheme-1/01b87da2-4022-4e99-bdbb-a2581eb024bb", this.lang, "班次名称"),
            "placeHolder": this.langService.transform("QueryScheme/query-scheme-1/01b87da2-4022-4e99-bdbb-a2581eb024bb/placeHolder", this.lang, ""),
            "control": {"id":"01b87da2-4022-4e99-bdbb-a2581eb024bb","controltype":"text","require":false,"className":""}
        }]
                
                

    @NgSubscription({
        name: 'SaveClick',
        token: 'DGMOMHQYBCGLForm-DGMOMHQYBCGLWHForm-4715846264',
    })
    public SaveClick(currentComponent: RootComponent, eventArgs: any) {
        currentComponent.viewModel.Load1.call(this, eventArgs);
    }
}