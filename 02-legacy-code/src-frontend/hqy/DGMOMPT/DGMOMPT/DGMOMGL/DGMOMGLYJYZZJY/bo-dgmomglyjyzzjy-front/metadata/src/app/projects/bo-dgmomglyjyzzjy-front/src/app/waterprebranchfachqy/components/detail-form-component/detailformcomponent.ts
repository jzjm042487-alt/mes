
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

import { DetailFormComponentViewmodel } from '../../viewmodels/detailformcomponentviewmodel';
import { DGMOMGLSYFCHQYRepository } from '../../models/dgmomglsyfchqyrepository';
import { LangService } from '../../lang/lang-pipe';

import { DetailFormComponentViewmodelForm } from '../../viewmodels/form/detailformcomponentviewmodelform';
import { DetailFormComponentViewmodelUIState } from '../../viewmodels/uistate/detailformcomponentviewmodeluistate';
import { edit1Handler } from '../../viewmodels/handlers/edit1handler';
import { save1Handler } from '../../viewmodels/handlers/save1handler';
import { cancel1Handler } from '../../viewmodels/handlers/cancel1handler';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-detailformcomponent',
    templateUrl: './detailformcomponent.html',
    styleUrls: ['./detailformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'detail-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLSYFCHQYRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: DetailFormComponentViewmodelForm },
        { provide: UIState, useClass: DetailFormComponentViewmodelUIState },
        { provide: ViewModel, useClass: DetailFormComponentViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: edit1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: save1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: cancel1Handler, multi: true },
        ]
})
export class DetailFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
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
    SectiondetailformsectionMainTitle = this.langService.transform("Section/detail-form-section/mainTitle", this.lang, "基本信息");
    SectiondetailformsectionSubTitle = this.langService.transform("Section/detail-form-section/subTitle", this.lang, "");
    postingDate_5722ad22_ai7d_PlaceHolder = this.langService.transform("DateBox/postingDate_5722ad22_ai7d/placeHolder", this.lang, "");
    lastCalibrationTime_b8de182f_b5c2_PlaceHolder = this.langService.transform("DateBox/lastCalibrationTime_b8de182f_b5c2/placeHolder", this.lang, "");
    validUntilTime_a05380ab_jr6t_PlaceHolder = this.langService.transform("DateBox/validUntilTime_a05380ab_jr6t/placeHolder", this.lang, "");
    slowInspectionTime_c860b078_9wcf_PlaceHolder = this.langService.transform("DateBox/slowInspectionTime_c860b078_9wcf/placeHolder", this.lang, "");
    enableStatus_affc57f3_9uiuEnumData = [
        {
            "name": this.langService.transform("EnumField/enableStatus_affc57f3_9uiu/enumData/0", this.lang, "停用"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("EnumField/enableStatus_affc57f3_9uiu/enumData/1", this.lang, "在用"),
            "value": "1",
            "disabled": false
        }
    ];
    enableStatus_affc57f3_9uiu_PlaceHolder = this.langService.transform("EnumField/enableStatus_affc57f3_9uiu/placeHolder", this.lang, "");
    unifiedNumber_571fec44_jns4_PlaceHolder = this.langService.transform("TextBox/unifiedNumber_571fec44_jns4/placeHolder", this.lang, "");
    deviceName_b0fa99a3_7ous_PlaceHolder = this.langService.transform("TextBox/deviceName_b0fa99a3_7ous/placeHolder", this.lang, "");
    model_4f776af3_juyv_PlaceHolder = this.langService.transform("TextBox/model_4f776af3_juyv/placeHolder", this.lang, "");
    measurementRange_cede082f_6e09_PlaceHolder = this.langService.transform("TextBox/measurementRange_cede082f_6e09/placeHolder", this.lang, "");
    accuracy_477f538e_lg0p_PlaceHolder = this.langService.transform("TextBox/accuracy_477f538e_lg0p/placeHolder", this.lang, "");
    slowInspectionNum_403f4fcf_qiau_PlaceHolder = this.langService.transform("TextBox/slowInspectionNum_403f4fcf_qiau/placeHolder", this.lang, "");
}