
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { BasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { DgYjyChangeFactorsRepository } from '../../models/dgyjychangefactorsrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { method1Handler } from '../../viewmodels/handlers/method1handler';
import { basicformviewmodelbeforeEmp1Handler } from '../../viewmodels/handlers/basicformviewmodelbeforeemp1handler';
import { DgYjyChangeFactorsFromTFrmControllerService as DgYjyChangeFactorsFromTFrmControllerService1 } from '../../services/dgyjychangefactorsfromt_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DgYjyChangeFactorsRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        DgYjyChangeFactorsFromTFrmControllerService1,
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: method1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: basicformviewmodelbeforeEmp1Handler, multi: true },
]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl')
    momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl: LookupGridComponent;
            
    @ViewChild('momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy')
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy: LookupGridComponent;
            
    @ViewChild('momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19')
    momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: BasicFormViewmodel;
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
        this.componentManagerService.appendControl('momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl', this.momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl);
        this.componentManagerService.appendControl('momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy', this.momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy);
        this.componentManagerService.appendControl('momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19', this.momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19);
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
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomFactoryNameMomFactoryNameMomFactoryNamef15e3db9jkklDialogTitle = this.langService.transform("LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl/dialogTitle", this.lang, "");
    momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl_PlaceHolder = this.langService.transform("LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkkl/placeHolder", this.lang, "");
    momFactoryName_MomFactoryName_MomFactoryName_f15e3db9_jkklQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomWorkCenterNameMomWorkCenterNameMomWorkCenterNamee3095388cssyDialogTitle = this.langService.transform("LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy/dialogTitle", this.lang, "");
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy_PlaceHolder = this.langService.transform("LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssy/placeHolder", this.lang, "");
    momWorkCenterName_MomWorkCenterName_MomWorkCenterName_e3095388_cssyQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomLineManagemenMomLineManagemenMomLineName4ca590b01k19DialogTitle = this.langService.transform("LookupEdit/momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19/dialogTitle", this.lang, "");
    momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19_PlaceHolder = this.langService.transform("LookupEdit/momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19/placeHolder", this.lang, "");
    momLineManagemen_MomLineManagemen_MomLineName_4ca590b0_1k19QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momChangeTimes_8cd808a2_uv4f_PlaceHolder = this.langService.transform("NumericBox/momChangeTimes_8cd808a2_uv4f/placeHolder", this.lang, "");
    momChangeTimes8cd808a2Uv4fTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momChangeFactors_8571a0b8_aqoaEnumData = [
        {
            "name": this.langService.transform("EnumField/momChangeFactors_8571a0b8_aqoa/enumData/0", this.lang, "管子外径变化"),
            "value": "0"
        },
        {
            "name": this.langService.transform("EnumField/momChangeFactors_8571a0b8_aqoa/enumData/1", this.lang, "管子壁厚变换 "),
            "value": "1"
        },
        {
            "name": this.langService.transform("EnumField/momChangeFactors_8571a0b8_aqoa/enumData/2", this.lang, "弯管半径变化"),
            "value": "2"
        },
        {
            "name": this.langService.transform("EnumField/momChangeFactors_8571a0b8_aqoa/enumData/3", this.lang, "管子规格变化"),
            "value": "3"
        }
    ];
    momChangeFactors_8571a0b8_aqoa_PlaceHolder = this.langService.transform("EnumField/momChangeFactors_8571a0b8_aqoa/placeHolder", this.lang, "");
}