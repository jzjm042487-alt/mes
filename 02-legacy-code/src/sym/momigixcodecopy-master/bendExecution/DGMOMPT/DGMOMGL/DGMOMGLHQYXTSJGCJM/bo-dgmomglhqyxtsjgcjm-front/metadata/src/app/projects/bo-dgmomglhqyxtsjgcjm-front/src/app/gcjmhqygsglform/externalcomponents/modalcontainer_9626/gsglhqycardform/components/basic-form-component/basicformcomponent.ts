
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

import { Modalcontainer9626gsglhqycardformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer9626gsglhqycardformGCJMHQYGSGLRepository } from '../../models/gcjmhqygsglrepository';
import { Modalcontainer9626gsglhqycardformLangService } from '../../lang/lang-pipe';

import { Modalcontainer9626gsglhqycardformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer9626gsglhqycardformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer9626gsglhqycardformmomCompanyTelFieldValueChangedHandler } from '../../viewmodels/handlers/momcompanytelfieldvaluechangedhandler';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'GSGLHqyCardForm-2cnn-component_gsglhqycardform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer9626gsglhqycardformGCJMHQYGSGLRepository },
        Modalcontainer9626gsglhqycardformLangService,
        { provide: NAMESPACE, useValue: 'GSGLHqyCardForm-2cnn-component_gsglhqycardform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer9626gsglhqycardformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer9626gsglhqycardformBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer9626gsglhqycardformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer9626gsglhqycardformmomCompanyTelFieldValueChangedHandler, multi: true },
        ]
})
export class Modalcontainer9626gsglhqycardformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer9626gsglhqycardformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer9626gsglhqycardformLangService,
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
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_9626_gsglhqycardform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_9626_gsglhqycardform_Section/basic-form-section/subTitle", this.lang, "");
    momCompanyType_d4fd1f51_tphxEnumData = [
        {
            "name": this.langService.transform("modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/enumData/0", this.lang, "核心公司"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/enumData/1", this.lang, "外委公司"),
            "value": "1"
        },
        {
            "name": this.langService.transform("modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/enumData/2", this.lang, "外协公司"),
            "value": "2"
        }
    ];
    momCompanyType_d4fd1f51_tphx_PlaceHolder = this.langService.transform("modalcontainer_9626_gsglhqycardform_EnumField/momCompanyType_d4fd1f51_tphx/placeHolder", this.lang, "");
    momCompanyCode_1cfa60d8_0tcy_PlaceHolder = this.langService.transform("modalcontainer_9626_gsglhqycardform_TextBox/momCompanyCode_1cfa60d8_0tcy/placeHolder", this.lang, "");
    momCompanyName_c6c6d820_j6h7_PlaceHolder = this.langService.transform("modalcontainer_9626_gsglhqycardform_TextBox/momCompanyName_c6c6d820_j6h7/placeHolder", this.lang, "");
    momCompanyAddress_4ae0799e_hvdm_PlaceHolder = this.langService.transform("modalcontainer_9626_gsglhqycardform_TextBox/momCompanyAddress_4ae0799e_hvdm/placeHolder", this.lang, "");
    momCompanyTel_7165b056_c1sa_PlaceHolder = this.langService.transform("modalcontainer_9626_gsglhqycardform_TextBox/momCompanyTel_7165b056_c1sa/placeHolder", this.lang, "");
}