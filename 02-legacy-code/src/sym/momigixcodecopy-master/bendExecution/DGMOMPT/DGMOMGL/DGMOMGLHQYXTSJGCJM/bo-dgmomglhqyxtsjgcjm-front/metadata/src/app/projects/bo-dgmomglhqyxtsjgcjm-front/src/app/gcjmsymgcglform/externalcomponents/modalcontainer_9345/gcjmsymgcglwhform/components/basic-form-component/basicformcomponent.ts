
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

import { Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLRepository } from '../../models/gcjmsymgcglrepository';
import { Modalcontainer9345gcjmsymgcglwhformLangService } from '../../lang/lang-pipe';

import { Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GCJMSYMGCGLWHForm-81pb-component_gcjmsymgcglwhform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer9345gcjmsymgcglwhformGCJMSYMGCGLRepository },
        Modalcontainer9345gcjmsymgcglwhformLangService,
        { provide: NAMESPACE, useValue: 'GCJMSYMGCGLWHForm-81pb-component_gcjmsymgcglwhform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer9345gcjmsymgcglwhformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9')
    associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer9345gcjmsymgcglwhformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer9345gcjmsymgcglwhformLangService,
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
        this.componentManagerService.appendControl('associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9', this.associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditassociatedAreaAssociatedAreaMomBaseName4ae78f2ddeg9DialogTitle = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/dialogTitle", this.lang, "");
    associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9_PlaceHolder = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/placeHolder", this.lang, "");
    associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momFactoryCode_3c4fce08_1n42_PlaceHolder = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryCode_3c4fce08_1n42/placeHolder", this.lang, "");
    momFactoryName_c306b650_y533_PlaceHolder = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryName_c306b650_y533/placeHolder", this.lang, "");
    momFactoryShortName_2d4f190b_eshj_PlaceHolder = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryShortName_2d4f190b_eshj/placeHolder", this.lang, "");
    momFactoryType_53fc1b37_pvfm_PlaceHolder = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryType_53fc1b37_pvfm/placeHolder", this.lang, "");
    momFactoryAddress_ea7ef11e_zesm_PlaceHolder = this.langService.transform("modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryAddress_ea7ef11e_zesm/placeHolder", this.lang, "");
}