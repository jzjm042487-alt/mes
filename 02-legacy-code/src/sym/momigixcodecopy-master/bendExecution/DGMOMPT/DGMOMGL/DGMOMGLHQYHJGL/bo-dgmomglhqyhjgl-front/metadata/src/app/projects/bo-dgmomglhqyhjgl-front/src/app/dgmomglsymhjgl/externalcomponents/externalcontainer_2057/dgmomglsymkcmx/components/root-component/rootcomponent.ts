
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
import { Externalcontainer2057dgmomglsymkcmxEventDeclaration } from '../../events/event';
import { FARRIS_DEVKIT_EXPRESSION_LISTENER_PROVIDERS, FARRIS_DEVKIT_EXPRESSION_EFFECTOR_PROVIDERS} from '@farris/devkit';
import { GSPFrameworkCommonService, resolveBasePath } from '@farris/rtf';
import { ENABLE_SERVER_SIDE_CHANGE_DETECTION_TOKEN } from '@farris/devkit';
import { WFSubmiteService } from '@gsp-wf/rtdevkit';
import { CloudprintService } from '@gsp-svc/cloudprint';
import { WFFlowchartService } from '@gsp-wf/ui-flowchart';

import { CHANGE_SET_POLICY_TOKEN } from '@farris/devkit';
import { TranslateToken, FARRIS_DEVKIT_EXPRESSION_ROOT_FRAME_PROVIDERS, FARRIS_DEVKIT_RULE_ROOT_FRAME_PROVIDERS } from '@farris/devkit';
import { VerifyDetailService } from '@farris/ui-verify-detail';
import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Externalcontainer2057dgmomglsymkcmxRootViewmodel } from '../../viewmodels/rootviewmodel';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXRepository } from '../../models/dgmomglljjckglkcmxrepository';
import { Externalcontainer2057dgmomglsymkcmxLangService } from '../../lang/lang-pipe';

import { Externalcontainer2057dgmomglsymkcmxRootViewmodelForm } from '../../viewmodels/form/rootviewmodelform';
import { Externalcontainer2057dgmomglsymkcmxRootViewmodelStateMachine } from '../../viewmodels/statemachine/rootviewmodelstatemachine';
import { Externalcontainer2057dgmomglsymkcmxRootViewmodelUIState } from '../../viewmodels/uistate/rootviewmodeluistate';
import { Externalcontainer2057dgmomglsymkcmxLoad1Handler } from '../../viewmodels/handlers/load1handler';
import { Externalcontainer2057dgmomglsymkcmxSearch1Handler } from '../../viewmodels/handlers/search1handler';
import { Externalcontainer2057dgmomglsymkcmxRemoveRows1Handler } from '../../viewmodels/handlers/removerows1handler';
import { Externalcontainer2057dgmomglsymkcmxAdd1Handler } from '../../viewmodels/handlers/add1handler';
import { Externalcontainer2057dgmomglsymkcmxView1Handler } from '../../viewmodels/handlers/view1handler';
import { Externalcontainer2057dgmomglsymkcmxEdit1Handler } from '../../viewmodels/handlers/edit1handler';
import { Externalcontainer2057dgmomglsymkcmxRemove1Handler } from '../../viewmodels/handlers/remove1handler';
import { Externalcontainer2057dgmomglsymkcmxFilter1Handler } from '../../viewmodels/handlers/filter1handler';
import { Externalcontainer2057dgmomglsymkcmxrootviewmodelLoad1Handler } from '../../viewmodels/handlers/rootviewmodelload1handler';
import { Externalcontainer2057dgmomglsymkcmxrootviewmodelLoad2Handler } from '../../viewmodels/handlers/rootviewmodelload2handler';
import { Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXProxy } from '../../models/dgmomglljjckglkcmxproxy';

@Component({
    selector: 'app-dgmomglsymkcmx4u5xcomponentdgmomglsymkcmxrootcomponent',
    templateUrl: './rootcomponent.html',
    styleUrls: ['./rootcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_root-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXRepository },
        Externalcontainer2057dgmomglsymkcmxLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Externalcontainer2057dgmomglsymkcmxRootViewmodelForm },
        { provide: StateMachine, useClass: Externalcontainer2057dgmomglsymkcmxRootViewmodelStateMachine },
        { provide: UIState, useClass: Externalcontainer2057dgmomglsymkcmxRootViewmodelUIState },
        FrameworkSessionService,
        UriService,
        { provide: FORM_METADATA_ID_TOKEN, useValue: '8638f1e8-e8ed-47fb-a18d-f4a4faabcd13' },
        Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXProxy,
        Externalcontainer2057dgmomglsymkcmxDGMOMGLLJJCKGLKCMXRepository,
        { provide: ViewModel, useClass: Externalcontainer2057dgmomglsymkcmxRootViewmodel },
        { provide: Declaration, useClass: Externalcontainer2057dgmomglsymkcmxEventDeclaration },
        { provide: TranslateToken, useExisting: Externalcontainer2057dgmomglsymkcmxLangService },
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
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxSearch1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxRemoveRows1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxAdd1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxView1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxEdit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxRemove1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxFilter1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxrootviewmodelLoad1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Externalcontainer2057dgmomglsymkcmxrootviewmodelLoad2Handler, multi: true },
        ]
})
export class Externalcontainer2057dgmomglsymkcmxRootComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-page-root  ';
    public viewModel: Externalcontainer2057dgmomglsymkcmxRootViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Externalcontainer2057dgmomglsymkcmxLangService,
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
        "text": this.langService.transform("externalcontainer_2057_dgmomglsymkcmx_button-add", this.lang, "新增"),
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_button-add",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-edit",
        "text": this.langService.transform("externalcontainer_2057_dgmomglsymkcmx_button-edit", this.lang, "编辑"),
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_button-edit",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-view",
        "text": this.langService.transform("externalcontainer_2057_dgmomglsymkcmx_button-view", this.lang, "查看"),
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_button-view",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-delete",
        "text": this.langService.transform("externalcontainer_2057_dgmomglsymkcmx_button-delete", this.lang, "删除"),
        "resourceId": "externalcontainer_2057_dgmomglsymkcmx_button-delete",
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

    @NgSubscription({
        name: 'onquery',
        token: 'DGMOMGLSYMHJGL-7847487527',
        paramMapCollection: [
            {
                frameId: 'DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_root-component',
                from: 'applymomwarehouseId',
                to: 'momWarehouseId'
            },
            {
                frameId: 'DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_root-component',
                from: 'applymomReservoirAreaId',
                to: 'momReservoirAreaId'
            }
        ]
    })
    public onquery(currentComponent: Externalcontainer2057dgmomglsymkcmxRootComponent, eventArgs: any) {
        currentComponent.viewModel.Filter1.call(this, eventArgs);
    }

    @NgSubscription({
        name: 'selectChange',
        token: 'DGMOMGLSYMHJGL-7847484652',
        paramMapCollection: [
            {
                frameId: 'DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_root-component',
                from: 'applymomwarehouseId',
                to: 'momWarehouseId'
            },
            {
                frameId: 'DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_root-component',
                from: 'applymomReservoirAreaId',
                to: 'momReservoirAreaId'
            }
        ]
    })
    public selectChange(currentComponent: Externalcontainer2057dgmomglsymkcmxRootComponent, eventArgs: any) {
        currentComponent.viewModel.Filter1.call(this, eventArgs);
    }
}