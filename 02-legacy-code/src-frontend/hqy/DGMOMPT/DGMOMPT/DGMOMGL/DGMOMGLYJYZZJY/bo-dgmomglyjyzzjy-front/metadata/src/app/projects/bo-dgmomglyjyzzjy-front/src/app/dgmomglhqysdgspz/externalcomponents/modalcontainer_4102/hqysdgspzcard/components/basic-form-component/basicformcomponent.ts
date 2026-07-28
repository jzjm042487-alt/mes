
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

import { Modalcontainer4102hqysdgspzcardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZRepository } from '../../models/dgmomglhqysdgspzrepository';
import { Modalcontainer4102hqysdgspzcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer4102hqysdgspzcardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer4102hqysdgspzcardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'HQYSDGSPZCard-116t-component_hqysdgspzcard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4102hqysdgspzcardDGMOMGLHQYSDGSPZRepository },
        Modalcontainer4102hqysdgspzcardLangService,
        { provide: NAMESPACE, useValue: 'HQYSDGSPZCard-116t-component_hqysdgspzcard' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer4102hqysdgspzcardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer4102hqysdgspzcardBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer4102hqysdgspzcardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer4102hqysdgspzcardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('workshop_Workshop_MomFactoryName_e04de722_tjto')
    workshop_Workshop_MomFactoryName_e04de722_tjto: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer4102hqysdgspzcardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer4102hqysdgspzcardLangService,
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
        this.componentManagerService.appendControl('workshop_Workshop_MomFactoryName_e04de722_tjto', this.workshop_Workshop_MomFactoryName_e04de722_tjto);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_4102_hqysdgspzcard_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_4102_hqysdgspzcard_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditworkshopWorkshopMomFactoryNamee04de722tjtoDialogTitle = this.langService.transform("modalcontainer_4102_hqysdgspzcard_LookupEdit/workshop_Workshop_MomFactoryName_e04de722_tjto/dialogTitle", this.lang, "");
    workshop_Workshop_MomFactoryName_e04de722_tjto_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_LookupEdit/workshop_Workshop_MomFactoryName_e04de722_tjto/placeHolder", this.lang, "");
    workshop_Workshop_MomFactoryName_e04de722_tjtoQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    workingDays_960294b3_zd28_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_NumericBox/workingDays_960294b3_zd28/placeHolder", this.lang, "");
    workingDays960294b3Zd28TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    numberOfWorkers_a3911ccb_be50_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_NumericBox/numberOfWorkers_a3911ccb_be50/placeHolder", this.lang, "");
    numberOfWorkersA3911ccbBe50TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    dailyWorkingHours_6073720a_vm3r_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_NumericBox/dailyWorkingHours_6073720a_vm3r/placeHolder", this.lang, "");
    dailyWorkingHours6073720aVm3rTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    type_a28670ca_reh5EnumData = [
        {
            "name": this.langService.transform("modalcontainer_4102_hqysdgspzcard_EnumField/type_a28670ca_reh5/enumData/0", this.lang, "产能计算"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("modalcontainer_4102_hqysdgspzcard_EnumField/type_a28670ca_reh5/enumData/1", this.lang, "工序对比"),
            "value": "1",
            "disabled": false
        }
    ];
    type_a28670ca_reh5_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_EnumField/type_a28670ca_reh5/placeHolder", this.lang, "");
    processName_fb5bcb45_flcw_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_TextBox/processName_fb5bcb45_flcw/placeHolder", this.lang, "");
    processCode_7b742922_smos_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_TextBox/processCode_7b742922_smos/placeHolder", this.lang, "");
    processGroup_78e43918_b1uj_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_TextBox/processGroup_78e43918_b1uj/placeHolder", this.lang, "");
    coefficient1_5a243d2b_scrp_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_TextBox/coefficient1_5a243d2b_scrp/placeHolder", this.lang, "");
    coefficient2_e1feef42_ae4u_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_TextBox/coefficient2_e1feef42_ae4u/placeHolder", this.lang, "");
    coefficient3_da779760_fef1_PlaceHolder = this.langService.transform("modalcontainer_4102_hqysdgspzcard_TextBox/coefficient3_da779760_fef1/placeHolder", this.lang, "");
}