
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
import { DGMOMGLHQYJXPZRepository } from '../../models/dgmomglhqyjxpzrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYJXPZRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq')
    processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq: LookupGridComponent;
            
    @ViewChild('standardProcess_StandardProcess_MomProcessName_e989367b_wl5y')
    standardProcess_StandardProcess_MomProcessName_e989367b_wl5y: LookupGridComponent;
            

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
        this.componentManagerService.appendControl('processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq', this.processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq);
        this.componentManagerService.appendControl('standardProcess_StandardProcess_MomProcessName_e989367b_wl5y', this.standardProcess_StandardProcess_MomProcessName_e989367b_wl5y);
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
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditprocessCorrelationProcessCorrelationMomProcessName696d94333ryqDialogTitle = this.langService.transform("LookupEdit/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/dialogTitle", this.lang, "");
    processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq_PlaceHolder = this.langService.transform("LookupEdit/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/placeHolder", this.lang, "");
    processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryqQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditstandardProcessStandardProcessMomProcessNamee989367bwl5yDialogTitle = this.langService.transform("LookupEdit/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/dialogTitle", this.lang, "");
    standardProcess_StandardProcess_MomProcessName_e989367b_wl5y_PlaceHolder = this.langService.transform("LookupEdit/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/placeHolder", this.lang, "");
    standardProcess_StandardProcess_MomProcessName_e989367b_wl5yQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    externalDiameter_d394ccf8_rzqa_PlaceHolder = this.langService.transform("TextBox/externalDiameter_d394ccf8_rzqa/placeHolder", this.lang, "");
    wallThickness_758ee45a_f1za_PlaceHolder = this.langService.transform("TextBox/wallThickness_758ee45a_f1za/placeHolder", this.lang, "");
    coefficient1_ef0d9229_vy49_PlaceHolder = this.langService.transform("TextBox/coefficient1_ef0d9229_vy49/placeHolder", this.lang, "");
    coefficient2_93fd5226_2z2t_PlaceHolder = this.langService.transform("TextBox/coefficient2_93fd5226_2z2t/placeHolder", this.lang, "");
    momLength_af65a7a9_b75m_PlaceHolder = this.langService.transform("TextBox/momLength_af65a7a9_b75m/placeHolder", this.lang, "");
    momWidth_42722542_4jm9_PlaceHolder = this.langService.transform("TextBox/momWidth_42722542_4jm9/placeHolder", this.lang, "");
    momHeight_d98c2813_pcym_PlaceHolder = this.langService.transform("TextBox/momHeight_d98c2813_pcym/placeHolder", this.lang, "");
}