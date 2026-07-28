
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

import { Modalcontainer6772unweldtesymhqycardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsRepository } from '../../models/unconvenlweldtemsrepository';
import { Modalcontainer6772unweldtesymhqycardLangService } from '../../lang/lang-pipe';

import { Modalcontainer6772unweldtesymhqycardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer6772unweldtesymhqycardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'UnWeldTesymhqyCard-47ae-component_unweldtesymhqycard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6772unweldtesymhqycardUnconvenlWeldTemsRepository },
        Modalcontainer6772unweldtesymhqycardLangService,
        { provide: NAMESPACE, useValue: 'UnWeldTesymhqyCard-47ae-component_unweldtesymhqycard' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6772unweldtesymhqycardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6772unweldtesymhqycardBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer6772unweldtesymhqycardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer6772unweldtesymhqycardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momPartType_MomPartType_MomPartType_a14f459c_jpq2')
    momPartType_MomPartType_MomPartType_a14f459c_jpq2: LookupGridComponent;
            
    @ViewChild('momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk')
    momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk: LookupGridComponent;
            
    @ViewChild('momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb')
    momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer6772unweldtesymhqycardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6772unweldtesymhqycardLangService,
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
        this.componentManagerService.appendControl('momPartType_MomPartType_MomPartType_a14f459c_jpq2', this.momPartType_MomPartType_MomPartType_a14f459c_jpq2);
        this.componentManagerService.appendControl('momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk', this.momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk);
        this.componentManagerService.appendControl('momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb', this.momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomPartTypeMomPartTypeMomPartTypea14f459cjpq2DialogTitle = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_LookupEdit/momPartType_MomPartType_MomPartType_a14f459c_jpq2/dialogTitle", this.lang, "");
    momPartType_MomPartType_MomPartType_a14f459c_jpq2_PlaceHolder = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_LookupEdit/momPartType_MomPartType_MomPartType_a14f459c_jpq2/placeHolder", this.lang, "");
    momPartType_MomPartType_MomPartType_a14f459c_jpq2QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomWorkShopMomWorkShopMomFactoryName6f81a1b5p9ukDialogTitle = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_LookupEdit/momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk/dialogTitle", this.lang, "");
    momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk_PlaceHolder = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_LookupEdit/momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9uk/placeHolder", this.lang, "");
    momWorkShop_MomWorkShop_MomFactoryName_6f81a1b5_p9ukQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomMakeStandardMomMakeStandardMomLevelNamee1c88550ymrbDialogTitle = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_LookupEdit/momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb/dialogTitle", this.lang, "");
    momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb_PlaceHolder = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_LookupEdit/momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrb/placeHolder", this.lang, "");
    momMakeStandard_MomMakeStandard_MomLevelName_e1c88550_ymrbQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momFormInfo_5d069d0e_0xp3_PlaceHolder = this.langService.transform("modalcontainer_6772_unweldtesymhqycard_TextBox/momFormInfo_5d069d0e_0xp3/placeHolder", this.lang, "");
}