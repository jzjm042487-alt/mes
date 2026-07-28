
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

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXRepository } from '../../models/dgmomglsymxtsjsblxrepository';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformLangService } from '../../lang/lang-pipe';

import { Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLSYMXTSJSBLXWHForm-pc83-component_dgmomglsymxtsjsblxwhform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7178dgmomglsymxtsjsblxwhformDGMOMGLSYMXTSJSBLXRepository },
        Modalcontainer7178dgmomglsymxtsjsblxwhformLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLSYMXTSJSBLXWHForm-pc83-component_dgmomglsymxtsjsblxwhform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momFactory_89588ad3_ntno')
    momFactory_89588ad3_ntno: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer7178dgmomglsymxtsjsblxwhformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7178dgmomglsymxtsjsblxwhformLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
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
        this.componentManagerService.appendControl('momFactory_89588ad3_ntno', this.momFactory_89588ad3_ntno);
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
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomFactory89588ad3ntnoDialogTitle = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_LookupEdit/momFactory_89588ad3_ntno/dialogTitle", this.lang, "");
    momFactory_89588ad3_ntno_PlaceHolder = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_LookupEdit/momFactory_89588ad3_ntno/placeHolder", this.lang, "");
    momFactory_89588ad3_ntnoQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momCategoryCode_149f1904_9x7b_PlaceHolder = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_TextBox/momCategoryCode_149f1904_9x7b/placeHolder", this.lang, "");
    momCategoryName_0c5cd30d_e8c5_PlaceHolder = this.langService.transform("modalcontainer_7178_dgmomglsymxtsjsblxwhform_TextBox/momCategoryName_0c5cd30d_e8c5/placeHolder", this.lang, "");
}