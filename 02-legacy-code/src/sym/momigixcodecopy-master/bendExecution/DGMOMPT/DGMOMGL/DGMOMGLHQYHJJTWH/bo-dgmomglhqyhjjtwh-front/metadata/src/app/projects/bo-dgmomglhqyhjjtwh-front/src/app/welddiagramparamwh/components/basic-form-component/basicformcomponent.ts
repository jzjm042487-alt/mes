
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
import { DGMOMGLHQYHJJTWHRepository } from '../../models/dgmomglhqyhjjtwhrepository';
import { LangService } from '../../lang/lang-pipe';

import { BasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { BasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { momPipelengthFieldValueChangedHandler } from '../../viewmodels/handlers/mompipelengthfieldvaluechangedhandler';
import { momPitchFieldValueChangedHandler } from '../../viewmodels/handlers/mompitchfieldvaluechangedhandler';
import { momFlatSteelPost1FieldValueChangedHandler } from '../../viewmodels/handlers/momflatsteelpost1fieldvaluechangedhandler';
import { momFlatSteelPost2FieldValueChangedHandler } from '../../viewmodels/handlers/momflatsteelpost2fieldvaluechangedhandler';
import { momWeldPos1FieldValueChangedHandler } from '../../viewmodels/handlers/momweldpos1fieldvaluechangedhandler';
import { momWeldPos2FieldValueChangedHandler } from '../../viewmodels/handlers/momweldpos2fieldvaluechangedhandler';
import { momSelDrawLookupPickedHandler } from '../../viewmodels/handlers/momseldrawlookuppickedhandler';
import { basicformviewmodelmomISendValFieldValueChange1Handler } from '../../viewmodels/handlers/basicformviewmodelmomisendvalfieldvaluechange1handler';
import { WeldDiagramParamWHFrmControllerService as WeldDiagramParamWHFrmControllerService1 } from '../../services/welddiagramparamwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: DGMOMGLHQYHJJTWHRepository },
        LangService,
        { provide: NAMESPACE, useValue: '' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: BasicFormViewmodelForm },
        { provide: UIState, useClass: BasicFormViewmodelUIState },
        WeldDiagramParamWHFrmControllerService1,
        { provide: ViewModel, useClass: BasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momPipelengthFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momPitchFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momFlatSteelPost1FieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momFlatSteelPost2FieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momWeldPos1FieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momWeldPos2FieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: momSelDrawLookupPickedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: basicformviewmodelmomISendValFieldValueChange1Handler, multi: true },
]
})
export class BasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momSelDraw_adea3ba6_029f')
    momSelDraw_adea3ba6_029f: LookupGridComponent;
            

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
        this.componentManagerService.appendControl('momSelDraw_adea3ba6_029f', this.momSelDraw_adea3ba6_029f);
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
    momSelDrawAdea3ba6029fLookupPicked = (data) => {
        return this.viewModel.momSelDrawLookupPicked.call(this, data);
    }; 
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomSelDrawadea3ba6029fDialogTitle = this.langService.transform("LookupEdit/momSelDraw_adea3ba6_029f/dialogTitle", this.lang, "");
    momSelDraw_adea3ba6_029f_PlaceHolder = this.langService.transform("LookupEdit/momSelDraw_adea3ba6_029f/placeHolder", this.lang, "");
    momSelDraw_adea3ba6_029fQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momPipelength_24cd1dc8_q5wt_PlaceHolder = this.langService.transform("NumericBox/momPipelength_24cd1dc8_q5wt/placeHolder", this.lang, "");
    momPipelength24cd1dc8Q5wtTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momSlope_f5a324e5_t11f_PlaceHolder = this.langService.transform("NumericBox/momSlope_f5a324e5_t11f/placeHolder", this.lang, "");
    momSlopeF5a324e5T11fTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momPitch_877ab412_0zrc_PlaceHolder = this.langService.transform("NumericBox/momPitch_877ab412_0zrc/placeHolder", this.lang, "");
    momPitch877ab4120zrcTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momFlatSteelPost1_4319840b_4wez_PlaceHolder = this.langService.transform("NumericBox/momFlatSteelPost1_4319840b_4wez/placeHolder", this.lang, "");
    momFlatSteelPost14319840b4wezTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momFlatSteelPost2_bf261fb0_s3t0_PlaceHolder = this.langService.transform("NumericBox/momFlatSteelPost2_bf261fb0_s3t0/placeHolder", this.lang, "");
    momFlatSteelPost2Bf261fb0S3t0TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momWeldPos1_d154005e_vws7_PlaceHolder = this.langService.transform("NumericBox/momWeldPos1_d154005e_vws7/placeHolder", this.lang, "");
    momWeldPos1D154005eVws7TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momWeldPos2_54aecb8e_q4tq_PlaceHolder = this.langService.transform("NumericBox/momWeldPos2_54aecb8e_q4tq/placeHolder", this.lang, "");
    momWeldPos254aecb8eQ4tqTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    momFlatSteelOrientation_fe922713_dfwhEnumData = [
        {
            "name": this.langService.transform("EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/SX", this.lang, "上下"),
            "value": "SX"
        },
        {
            "name": this.langService.transform("EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/ZY", this.lang, "左右"),
            "value": "ZY"
        },
        {
            "name": this.langService.transform("EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/XS", this.lang, "下上"),
            "value": "XS"
        },
        {
            "name": this.langService.transform("EnumField/momFlatSteelOrientation_fe922713_dfwh/enumData/YZ", this.lang, "右左"),
            "value": "YZ"
        }
    ];
    momFlatSteelOrientation_fe922713_dfwh_PlaceHolder = this.langService.transform("EnumField/momFlatSteelOrientation_fe922713_dfwh/placeHolder", this.lang, "");
    momDiagram_a8b3ba0a_sepq_PlaceHolder = this.langService.transform("TextBox/momDiagram_a8b3ba0a_sepq/placeHolder", this.lang, "");
    momGasCutting_04c15fd4_sdjf_PlaceHolder = this.langService.transform("TextBox/momGasCutting_04c15fd4_sdjf/placeHolder", this.lang, "");
    momDrawNoView_dadc9709_v4up_PlaceHolder = this.langService.transform("TextBox/momDrawNoView_dadc9709_v4up/placeHolder", this.lang, "");
}