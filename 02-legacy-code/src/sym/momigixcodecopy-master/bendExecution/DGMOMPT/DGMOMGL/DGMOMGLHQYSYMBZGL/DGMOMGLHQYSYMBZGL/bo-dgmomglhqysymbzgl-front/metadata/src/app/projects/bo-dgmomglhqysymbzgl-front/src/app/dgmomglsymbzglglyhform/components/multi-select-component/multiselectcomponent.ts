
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

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { MultiSelectComponentViewmodel } from '../../viewmodels/multiselectcomponentviewmodel';
import { GspUserWithOrgNameRepository } from '../../models/gspuserwithorgnamerepository';
import { LangService } from '../../lang/lang-pipe';

import { MultiSelectComponentViewmodelForm } from '../../viewmodels/form/multiselectcomponentviewmodelform';
import { MultiSelectComponentViewmodelUIState } from '../../viewmodels/uistate/multiselectcomponentviewmodeluistate';
import { multiselectcomponentviewmodelcancel1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodelcancel1handler';
import { multiselectcomponentviewmodeladdActEmployee1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodeladdactemployee1handler';
import { multiselectcomponentviewmodelClose1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodelclose1handler';
import { multiselectcomponentviewmodeladdActEmployee2Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodeladdactemployee2handler';
import { multiselectcomponentviewmodelinitSelectids1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodelinitselectids1handler';
import { multiselectcomponentviewmodelAddWithDimension1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodeladdwithdimension1handler';
import { multiselectcomponentviewmodelinitSelectids2Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodelinitselectids2handler';
import { multiselectcomponentviewmodelonNumberChange1Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodelonnumberchange1handler';
import { multiselectcomponentviewmodelonNumberChange2Handler } from '../../viewmodels/handlers/multiselectcomponentviewmodelonnumberchange2handler';
import { DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service as DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service1 } from '../../services/dgmomglsymbzglglyhform_frm_dgmomglsymbzglglyhformfrmcontrollerservice3';
import { DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService as DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService1 } from '../../services/dgmomglsymbzglglyhform_frm_actemployeecmp';
import { DGMOMGLSYMBZGLGLYHFormFrmControllerService as DGMOMGLSYMBZGLGLYHFormFrmControllerService1 } from '../../services/dgmomglsymbzglglyhform_frm_controller';

@Component({
    selector: 'app-multiselectcomponent',
    templateUrl: './multiselectcomponent.html',
    styleUrls: ['./multiselectcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'multi-select-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: GspUserWithOrgNameRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: MultiSelectComponentViewmodelForm },
        { provide: UIState, useClass: MultiSelectComponentViewmodelUIState },
        DGMOMGLSYMBZGLGLYHFormFrmDGMOMGLSYMBZGLGLYHFormFrmControllerService3Service1,
        DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService1,
        DGMOMGLSYMBZGLGLYHFormFrmControllerService1,
        { provide: ViewModel, useClass: MultiSelectComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodelcancel1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodeladdActEmployee1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodelClose1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodeladdActEmployee2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodelinitSelectids1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodelAddWithDimension1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodelinitSelectids2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodelonNumberChange1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: multiselectcomponentviewmodelonNumberChange2Handler, multi: true },
        ]
})
export class MultiSelectComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'flex-fill d-flex flex-row ';
    public viewModel: MultiSelectComponentViewmodel;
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
        private focusInvalidService: FocusInvalidService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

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
        this.onFormLoad(); 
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
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
        this.viewModel.multiselectcomponentviewmodelinitSelectids2(); 
    } 
    pageHeaderToolbarToolbarItems = [{
        "id": "button-save",
        "text": this.langService.transform("button-save", this.lang, "保存"),
        "resourceId": "button-save",
        "isDP": false,
        "class": "btn-primary",
        "tipsEnable": false,
        "icon": "",
        "children": []
        },{
        "id": "button-cancel",
        "text": this.langService.transform("button-cancel", this.lang, "取消"),
        "resourceId": "button-cancel",
        "isDP": false,
        "tipsEnable": false,
        "icon": "",
        "children": []
        }
    ]; 

    pageHeaderToolbarToolbarItemsStates = {
        'button-save': false,
        'button-cancel': false,
    };
    pageHeaderToolbarToolbarItemsVisibleStates = {
        'button-save': true,
        'button-cancel': true,
    };

    pageHeaderToolbarClickHandler (args) {
        
        switch (args.id) {

            case 'button-save': 
                this.viewModel.multiselectcomponentviewmodeladdActEmployee2(args);
                this.trigger('SaveClickEvent');
                break;
            case 'button-cancel': 
                this.viewModel.multiselectcomponentviewmodelClose1(args);
                break;
        }
    }
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
}