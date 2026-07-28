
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

import { Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository } from '../../models/dgmomglhcdyrepository';
import { Modalcontainer0985designatedweldingmaterialsubstitutionLangService } from '../../lang/lang-pipe';

import { Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DesignatedWeldingMaterialSubstitution-8k7q-component_designatedweldingmaterialsubstitution_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0985designatedweldingmaterialsubstitutionDGMOMGLHCDYRepository },
        Modalcontainer0985designatedweldingmaterialsubstitutionLangService,
        { provide: NAMESPACE, useValue: 'DesignatedWeldingMaterialSubstitution-8k7q-component_designatedweldingmaterialsubstitution' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6')
    momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer0985designatedweldingmaterialsubstitutionBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0985designatedweldingmaterialsubstitutionLangService,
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
        this.componentManagerService.appendControl('momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6', this.momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_Section/basic-form-section/mainTitle", this.lang, "焊材信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomPartPlanldMomPartPlanldmomPartsDrawingName9bc559b66oo6DialogTitle = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_LookupEdit/momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6/dialogTitle", this.lang, "");
    momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6_PlaceHolder = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_LookupEdit/momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6/placeHolder", this.lang, "");
    momPartPlanld_MomPartPlanld_momPartsDrawingName_9bc559b6_6oo6QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momTime_75d4f601_3h9s_PlaceHolder = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_DateBox/momTime_75d4f601_3h9s/placeHolder", this.lang, "");
    momSubstituteType_af30ab90_rxv1EnumData = [
        {
            "name": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_EnumField/momSubstituteType_af30ab90_rxv1/enumData/0", this.lang, "指定代用"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_EnumField/momSubstituteType_af30ab90_rxv1/enumData/1", this.lang, "普通代用"),
            "value": "1",
            "disabled": false
        },
        {
            "name": this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_EnumField/momSubstituteType_af30ab90_rxv1/enumData/2", this.lang, "组合代用"),
            "value": "2",
            "disabled": false
        }
    ];
    momSubstituteType_af30ab90_rxv1_PlaceHolder = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_EnumField/momSubstituteType_af30ab90_rxv1/placeHolder", this.lang, "");
    momUseCode_8bec3ee2_i5yn_PlaceHolder = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_TextBox/momUseCode_8bec3ee2_i5yn/placeHolder", this.lang, "");
    momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_znik_PlaceHolder = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_TextBox/momPartPlanld_MomPartPlanld_momJobNumber_7e5ef4e8_znik/placeHolder", this.lang, "");
    momPartPlanld_MomPartPlanld_momPartsDrawingNumber_cc26d5c1_lp6d_PlaceHolder = this.langService.transform("modalcontainer_0985_designatedweldingmaterialsubstitution_TextBox/momPartPlanld_MomPartPlanld_momPartsDrawingNumber_cc26d5c1_lp6d/placeHolder", this.lang, "");
}