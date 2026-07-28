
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

import { DetailFormComponentViewmodel } from '../../viewmodels/detailformcomponentviewmodel';
import { DGMOMGLSYMWTQDFKRepository } from '../../models/dgmomglsymwtqdfkrepository';
import { LangService } from '../../lang/lang-pipe';

import { DetailFormComponentViewmodelForm } from '../../viewmodels/form/detailformcomponentviewmodelform';
import { DetailFormComponentViewmodelUIState } from '../../viewmodels/uistate/detailformcomponentviewmodeluistate';

@Component({
    selector: 'app-detailformcomponent',
    templateUrl: './detailformcomponent.html',
    styleUrls: ['./detailformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'detail-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYMWTQDFKRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: DetailFormComponentViewmodelForm },
        { provide: UIState, useClass: DetailFormComponentViewmodelUIState },
        { provide: ViewModel, useClass: DetailFormComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class DetailFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momPartNumber_ca0d805d_qzsh')
    momPartNumber_ca0d805d_qzsh: LookupGridComponent;
            
    @ViewChild('proposeWorkshop_f0a6b19c_f3lb')
    proposeWorkshop_f0a6b19c_f3lb: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'd-block ';
    public viewModel: DetailFormComponentViewmodel;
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
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momPartNumber_ca0d805d_qzsh', this.momPartNumber_ca0d805d_qzsh);
        this.componentManagerService.appendControl('proposeWorkshop_f0a6b19c_f3lb', this.proposeWorkshop_f0a6b19c_f3lb);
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
    LookupEditmomPartNumberca0d805dqzshDialogTitle = this.langService.transform("LookupEdit/momPartNumber_ca0d805d_qzsh/dialogTitle", this.lang, "");
    momPartNumber_ca0d805d_qzsh_PlaceHolder = this.langService.transform("LookupEdit/momPartNumber_ca0d805d_qzsh/placeHolder", this.lang, "");
    momPartNumber_ca0d805d_qzshQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditproposeWorkshopf0a6b19cf3lbDialogTitle = this.langService.transform("LookupEdit/proposeWorkshop_f0a6b19c_f3lb/dialogTitle", this.lang, "");
    proposeWorkshop_f0a6b19c_f3lb_PlaceHolder = this.langService.transform("LookupEdit/proposeWorkshop_f0a6b19c_f3lb/placeHolder", this.lang, "");
    proposeWorkshop_f0a6b19c_f3lbQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    proposeTime_5efa5cc6_v3zc_PlaceHolder = this.langService.transform("DateBox/proposeTime_5efa5cc6_v3zc/placeHolder", this.lang, "");
    momProblemNumber_7a9969ff_6lio_PlaceHolder = this.langService.transform("TextBox/momProblemNumber_7a9969ff_6lio/placeHolder", this.lang, "");
    partName_f25e4959_zo5r_PlaceHolder = this.langService.transform("TextBox/partName_f25e4959_zo5r/placeHolder", this.lang, "");
    momQuestion_76eb9b6d_zvoz_PlaceHolder = this.langService.transform("TextBox/momQuestion_76eb9b6d_zvoz/placeHolder", this.lang, "");
    momDescription_b1ff3411_tnwf_PlaceHolder = this.langService.transform("TextBox/momDescription_b1ff3411_tnwf/placeHolder", this.lang, "");
    suggestedHandMethod_130a651f_5dwj_PlaceHolder = this.langService.transform("TextBox/suggestedHandMethod_130a651f_5dwj/placeHolder", this.lang, "");
    proposer_4558557d_ia44_PlaceHolder = this.langService.transform("TextBox/proposer_4558557d_ia44/placeHolder", this.lang, "");
}