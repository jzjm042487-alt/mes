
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
import { Modalcontainer8015wtqdfkwh104EventDeclaration } from '../../events/event';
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

import { Modalcontainer8015wtqdfkwh104RootViewmodel } from '../../viewmodels/rootviewmodel';
import { Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository } from '../../models/dgmomglsymwtqdfk104repository';
import { Modalcontainer8015wtqdfkwh104LangService } from '../../lang/lang-pipe';

import { Modalcontainer8015wtqdfkwh104RootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Modalcontainer8015wtqdfkwh104RootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Modalcontainer8015wtqdfkwh104RootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Modalcontainer8015wtqdfkwh104Load1Handler } from '../../viewmodels/handlers/load1handler';
import { Modalcontainer8015wtqdfkwh104LoadAndAdd1Handler } from '../../viewmodels/handlers/loadandadd1handler';
import { Modalcontainer8015wtqdfkwh104LoadAndView1Handler } from '../../viewmodels/handlers/loadandview1handler';
import { Modalcontainer8015wtqdfkwh104LoadAndEdit1Handler } from '../../viewmodels/handlers/loadandedit1handler';
import { Modalcontainer8015wtqdfkwh104Add1Handler } from '../../viewmodels/handlers/add1handler';
import { Modalcontainer8015wtqdfkwh104Edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Modalcontainer8015wtqdfkwh104WHSave1Handler } from '../../viewmodels/handlers/whsave1handler';
import { Modalcontainer8015wtqdfkwh104Cancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { Modalcontainer8015wtqdfkwh104ChangeItem1Handler } from '../../viewmodels/handlers/changeitem1handler';
import { Modalcontainer8015wtqdfkwh104ChangeItem2Handler } from '../../viewmodels/handlers/changeitem2handler';
import { Modalcontainer8015wtqdfkwh104submitWithBizDefKey1Handler } from '../../viewmodels/handlers/submitwithbizdefkey1handler';
import { Modalcontainer8015wtqdfkwh104cancelSubmitWithDataId1Handler } from '../../viewmodels/handlers/cancelsubmitwithdataid1handler';
import { Modalcontainer8015wtqdfkwh104rootviewmodelUploadAndBatchAddRows1Handler } from '../../viewmodels/handlers/rootviewmodeluploadandbatchaddrows1handler';
import { Modalcontainer8015wtqdfkwh104rootviewmodelPreviewByAttachmentInfoFieldPath1Handler } from '../../viewmodels/handlers/rootviewmodelpreviewbyattachmentinfofieldpath1handler';
import { Modalcontainer8015wtqdfkwh104rootviewmodelPreviewByAttachmentInfoFieldPath2Handler } from '../../viewmodels/handlers/rootviewmodelpreviewbyattachmentinfofieldpath2handler';
import { Modalcontainer8015wtqdfkwh104rootviewmodelUploadAndBatchAddRows2Handler } from '../../viewmodels/handlers/rootviewmodeluploadandbatchaddrows2handler';
import { Modalcontainer8015wtqdfkwh104rootviewmodelUploadAndBatchAddRows3Handler } from '../../viewmodels/handlers/rootviewmodeluploadandbatchaddrows3handler';
import { Modalcontainer8015wtqdfkwh104rootviewmodelPreviewByAttachmentInfoFieldPath3Handler } from '../../viewmodels/handlers/rootviewmodelpreviewbyattachmentinfofieldpath3handler';
import { Modalcontainer8015wtqdfkwh104componentOnInitHandler } from '../../viewmodels/handlers/componentoninithandler';
import { Modalcontainer8015wtqdfkwh104toolBarItemClickHandler } from '../../viewmodels/handlers/toolbaritemclickhandler';
import { Modalcontainer8015wtqdfkwh104rootSaveAndClose1Handler } from '../../viewmodels/handlers/rootsaveandclose1handler';
import { WTQDFKWH104FrmControllerService as WTQDFKWH104FrmControllerService1 } from '../../services/wtqdfkwh104_frm_controller';
import { Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Proxy } from '../../models/dgmomglsymwtqdfk104proxy';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-wtqdfkwh104kaj7componentwtqdfkwh104rootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'WTQDFKWH104-kaj7-component_wtqdfkwh104_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository },
        Modalcontainer8015wtqdfkwh104LangService,
        { provide: NAMESPACE, useValue: 'WTQDFKWH104-kaj7-component_wtqdfkwh104' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8015wtqdfkwh104RootViewmodelForm },
        { provide: StateMachine, useClass: Modalcontainer8015wtqdfkwh104RootViewmodelStateMachine },
        { provide: UIState, useClass: Modalcontainer8015wtqdfkwh104RootViewmodelUIState },
        WTQDFKWH104FrmControllerService1,
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '1ed2c571-75a8-4fe7-84a2-2967e816032b' },
        Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Proxy,
        Modalcontainer8015wtqdfkwh104DGMOMGLSYMWTQDFK104Repository,
        { provide: ViewModel, useClass: Modalcontainer8015wtqdfkwh104RootViewmodel },
        { provide: Declaration, useClass: Modalcontainer8015wtqdfkwh104EventDeclaration },
        { provide: TranslateToken, useExisting: Modalcontainer8015wtqdfkwh104LangService },
        { provide: ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN, useValue: true},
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104Load1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104LoadAndAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104LoadAndView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104LoadAndEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104Add1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104Edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104WHSave1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104Cancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104ChangeItem1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104ChangeItem2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104submitWithBizDefKey1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104cancelSubmitWithDataId1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootviewmodelUploadAndBatchAddRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootviewmodelPreviewByAttachmentInfoFieldPath1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootviewmodelPreviewByAttachmentInfoFieldPath2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootviewmodelUploadAndBatchAddRows2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootviewmodelUploadAndBatchAddRows3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootviewmodelPreviewByAttachmentInfoFieldPath3Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104componentOnInitHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104toolBarItemClickHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer8015wtqdfkwh104rootSaveAndClose1Handler, multi: true },
        ]
})
export class Modalcontainer8015wtqdfkwh104RootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Modalcontainer8015wtqdfkwh104RootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8015wtqdfkwh104LangService,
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
        this.viewModel.componentOnInit(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-add",
        "text": this.langService.transform("modalcontainer_8015_wtqdfkwh104_button-add", this.lang, "新增"),
        "resourceId": "modalcontainer_8015_wtqdfkwh104_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("modalcontainer_8015_wtqdfkwh104_button-edit", this.lang, "编辑"),
        "resourceId": "modalcontainer_8015_wtqdfkwh104_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-save",
        "text": this.langService.transform("modalcontainer_8015_wtqdfkwh104_button-save", this.lang, "保存"),
        "resourceId": "modalcontainer_8015_wtqdfkwh104_button-save",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("modalcontainer_8015_wtqdfkwh104_button-cancel", this.lang, "取消"),
        "resourceId": "modalcontainer_8015_wtqdfkwh104_button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-approve",
        "text": this.langService.transform("modalcontainer_8015_wtqdfkwh104_button-approve", this.lang, "提交审批"),
        "resourceId": "modalcontainer_8015_wtqdfkwh104_button-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel-approve",
        "text": this.langService.transform("modalcontainer_8015_wtqdfkwh104_button-cancel-approve", this.lang, "取消提交审批"),
        "resourceId": "modalcontainer_8015_wtqdfkwh104_button-cancel-approve",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-add': !this.viewModel.stateMachine['canAdd'],
        'button-edit': !this.viewModel.stateMachine['canEdit'],
        'button-save': !this.viewModel.stateMachine['canSave'],
        'button-cancel': !this.viewModel.stateMachine['canCancel'],
        'button-approve': !this.viewModel.stateMachine['canApprove'],
        'button-cancel-approve': !this.viewModel.stateMachine['canCancelApprove'],
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-add': !this.viewModel.stateMachine['inWF'],
        'button-edit': true,
        'button-save': true,
        'button-cancel': true,
        'button-approve': false,
        'button-cancel-approve': false,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-add': 
                this.viewModel.Add1(args);
                break;
            case 'button-edit': 
                this.viewModel.Edit1(args);
                break;
            case 'button-save': 
                this.viewModel.toolBarItemClick(args);
                this.trigger('save');
                break;
            case 'button-cancel': 
                this.viewModel.Cancel1(args);
                break;
            case 'button-approve': 
                this.viewModel.submitWithBizDefKey1(args);
                break;
            case 'button-cancel-approve': 
                this.viewModel.cancelSubmitWithDataId1(args);
                break;
        }
    }
    tabsToolbarStates = {
        'picturebeforeAddButton1': false,
        'tabToolbarItem-3247': false,
        'tabToolbarItem-6wg1': false,
        'picturebeforeRemoveButton': false,
        'picturebeforeAddButton2': false,
        'tabToolbarItem-hpho2': false,
        'tabToolbarItem-3kqb': false,
        'picturebeforeRemoveButto2': false,
    };
    tabsToolbarVisibleStates = {
        'picturebeforeAddButton1': false,
        'tabToolbarItem-3247': true,
        'tabToolbarItem-6wg1': true,
        'picturebeforeRemoveButton': true,
        'picturebeforeAddButton2': false,
        'tabToolbarItem-hpho2': true,
        'tabToolbarItem-3kqb': true,
        'picturebeforeRemoveButto2': true,
    };
    picturebeforeTabToolbar = {
        position: 'inHead',
        contents: [
            {
                    id: 'picturebeforeAddButton1',
                    disable: false,
                    visible: false,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_picturebeforeAddButton1", this.lang, "新增"),
                    click: () => { this.viewModel.picturebeforeComponentViewmodel.picturebeforeAddItem1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-3247',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_tabToolbarItem-3247", this.lang, "上传"),
                    click: () => { this.viewModel.rootviewmodelUploadAndBatchAddRows1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-6wg1',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_tabToolbarItem-6wg1", this.lang, "预览"),
                    click: () => { this.viewModel.rootviewmodelPreviewByAttachmentInfoFieldPath3(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'picturebeforeRemoveButton',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_picturebeforeRemoveButton", this.lang, "删除"),
                    click: () => { this.viewModel.picturebeforeComponentViewmodel.rootBatchDelete1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    picturebeforeTabToolbar2 = {
        position: 'inHead',
        contents: [
            {
                    id: 'picturebeforeAddButton2',
                    disable: false,
                    visible: false,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_picturebeforeAddButton2", this.lang, "新增"),
                    click: () => { this.viewModel.picturebeforeComponentViewmodel.picturebeforeAddItem1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-hpho2',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_tabToolbarItem-hpho2", this.lang, "上传"),
                    click: () => { this.viewModel.rootviewmodelUploadAndBatchAddRows3(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'tabToolbarItem-3kqb',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_tabToolbarItem-3kqb", this.lang, "预览"),
                    click: () => { this.viewModel.rootviewmodelPreviewByAttachmentInfoFieldPath1(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            },
            {
                    id: 'picturebeforeRemoveButto2',
                    disable: false,
                    visible: true,
                    title: this.langService.transform("modalcontainer_8015_wtqdfkwh104_picturebeforeRemoveButto2", this.lang, "删除"),
                    click: () => { this.viewModel.pictureafterMf83ComponentViewmodel.rootBatchDelete2(); },
                    split: false,
                    isDP: false,
                    children: [],
                    appearance: {
                        "class": "btn btn-secondary f-btn-ml",
                    }
            }
        ]
    }
    picturebeforetabpage = this.langService.transform("modalcontainer_8015_wtqdfkwh104_picturebefore-tab-page", this.lang, "整改前图片");
    tabpage3729 = this.langService.transform("modalcontainer_8015_wtqdfkwh104_tabpage_3729", this.lang, "整改后图片");
    sectionsToolbarStates = {
    }
    sectionsToolbarVisibleStates = {
    };
    detailSectionToolbar = {
        position: 'inHead',
        contents: [
        ]
    };
    SectiondetailsectionMainTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_Section/detail-section/mainTitle", this.lang, "");
    SectiondetailsectionSubTitle = this.langService.transform("modalcontainer_8015_wtqdfkwh104_Section/detail-section/subTitle", this.lang, "");
}